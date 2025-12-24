package gateway.security.filter;

import commons.mvc.WebResult;
import gateway.security.SecurityConfig;
import gateway.security.authentication.UserTokenDetail;
import gateway.security.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import system.api.ISystemClient;
import system.domain.SystemUser;

import java.io.IOException;
import java.util.List;

public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private ISystemClient systemClient;
    @Autowired
    private MessageSource messageSource;
    @Value("${spring.application.name}")
    private String applicationName;
    @Value("${framework.security.expires-second}")
    private int expiresSecond;
    private void tokenIsNotValid(HttpServletRequest request, HttpServletResponse response,String error) throws ServletException, IOException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        if (StringUtils.isBlank(error)) {
            error =this.messageSource.getMessage("security.jwt.invalid",null,request.getLocale());
        }
        request.setAttribute("error",error);
        request.getRequestDispatcher(SecurityConfig.REQUIRE_AUTHENTICATION).forward(request, response);
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization=request.getHeader("Authorization");
        if (StringUtils.isNotBlank(authorization)&&StringUtils.startsWithIgnoreCase(authorization, "Bearer ")) {
            String token=StringUtils.substringAfter(authorization,"Bearer ");
            if (StringUtils.isBlank(token)) {
                tokenIsNotValid(request,response,null);
            }
            String username= JwtUtil.decodeJwtSubject(token);
            if (StringUtils.isBlank(username)) {
                tokenIsNotValid(request,response,null);
            }
            WebResult<SystemUser> userWebResult=this.systemClient.getSystemUser(username);
            if (!userWebResult.isSuccess()){
                String error=userWebResult.getError();
                tokenIsNotValid(request,response,error);
            }
            SystemUser systemUser=userWebResult.getData();
            if (systemUser==null) {
                tokenIsNotValid(request,response,null);
            }
            String password=systemUser.getPassword();
            boolean valid=JwtUtil.verifierJwt(password,token);
            if (!valid) {
                tokenIsNotValid(request,response,null);
            }
            WebResult<List<String>> roleNamesResult=this.systemClient.findRoleNames(username);
            if (!roleNamesResult.isSuccess()){
                String error=roleNamesResult.getError();
                tokenIsNotValid(request,response,error);
            }
            List<String> roleNames=roleNamesResult.getData();
            List<GrantedAuthority> authorities= AuthorityUtils.createAuthorityList(roleNames);
            UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(username,password,authorities);
            String accessToken= JwtUtil.encodeJwt(applicationName,username,password,expiresSecond);
            UserTokenDetail detail=new UserTokenDetail();
            detail.setLocale(request.getLocale());
            detail.setIpAddress(request.getRemoteAddr());
            detail.setAccessToken(accessToken);
            authToken.setDetails(detail);
            SecurityContextHolder.getContext().setAuthentication(authToken);
            filterChain.doFilter(request,response);
        }else {
            filterChain.doFilter(request,response);
        }
    }
}
