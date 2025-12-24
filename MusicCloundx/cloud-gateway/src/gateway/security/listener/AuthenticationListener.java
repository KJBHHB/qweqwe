package gateway.security.listener;

import gateway.security.authentication.UserTokenDetail;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.authentication.event.LogoutSuccessEvent;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import system.domain.AuthLog;

import java.util.Date;

@Component
public class AuthenticationListener {
    @Autowired
    private AmqpTemplate amqpTemplate;
    @Value("${framework.message.exchange-name}")
    private String exchangeName;

    @Value("${framework.message.router-key.auth-log}")
    private String authLogRouterKey;
    @Autowired
    private MessageSource messageSource;
    private void sendAuthLogMessage(String userName, UserTokenDetail detail,
            AuthLog.AuthType authType,Boolean success, String message){
        AuthLog authLog=new AuthLog();
        authLog.setAuthType(authType);
        authLog.setSuccess(success);
        authLog.setAuthTime(new Date());
        authLog.setLocale(detail.getLocale());
        authLog.setIpAddress(detail.getIpAddress());
        authLog.setUserName(userName);
        authLog.setMessage(message);
        this.amqpTemplate.convertAndSend(exchangeName,authLogRouterKey,authLog);
    }
    @EventListener({AuthenticationSuccessEvent.class})
    @Async
    public void onAuthenticationSuccessEvent(AuthenticationSuccessEvent event){
        Authentication authentication=event.getAuthentication();
        String userName=authentication.getPrincipal().toString();
        UserTokenDetail detail= (UserTokenDetail) authentication.getDetails();
        String message=messageSource.getMessage("security.login.success", null, detail.getLocale());
        this.sendAuthLogMessage(userName,detail, AuthLog.AuthType.login,true,message);
    }
    @EventListener({LogoutSuccessEvent.class})
    @Async
    public void onLogoutSuccessEvent(LogoutSuccessEvent event){
        Authentication authentication=event.getAuthentication();
        UserTokenDetail detail= (UserTokenDetail) authentication.getDetails();
        String userName=authentication.getPrincipal().toString();
        String message=messageSource.getMessage("security.logout.success", null, detail.getLocale());
        this.sendAuthLogMessage(userName,detail, AuthLog.AuthType.logout,true,message);
    }
    @EventListener({AbstractAuthenticationFailureEvent.class})
    @Async
    public void onAuthenticationFailureEvent(AbstractAuthenticationFailureEvent event){
        Authentication authentication=event.getAuthentication();
        if (authentication!=null){
            UserTokenDetail detail= (UserTokenDetail) authentication.getDetails();
            String userName=authentication.getPrincipal().toString();
            String message=event.getException().getMessage();
            this.sendAuthLogMessage(userName,detail, AuthLog.AuthType.login,false,message);
        }
    }
}
