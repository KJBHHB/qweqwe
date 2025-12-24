package system.message;

import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import system.domain.AuthLog;
import system.service.IAuthLogService;

@Component
public class AuthLogListener {
    @Autowired
    private IAuthLogService authLogService;
    @RabbitListener(bindings = {
        @QueueBinding(
            value = @Queue(value = "${spring.application.name}",ignoreDeclarationExceptions = "true",durable = "true"),
            exchange = @Exchange(value = "${framework.message.exchange-name}",ignoreDeclarationExceptions = "true"),
            key = "${framework.message.router-key.auth-log}"
        )
    },errorHandler = AuthLogErrorHandler.ID)
    public void onAuthLogMessage(AuthLog authLog){
        this.authLogService.addAuthLog(authLog);
    }
}
