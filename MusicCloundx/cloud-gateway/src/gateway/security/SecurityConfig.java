package gateway.security;

import gateway.security.authentication.UserNamePasswordAuthenticationProvider;
import gateway.security.authentication.UserTokenDetail;
import gateway.security.filter.JwtFilter;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
@ComponentScan({
    "gateway.security.authentication",
    "gateway.security.listener",
    "gateway.security.rest"
})
@ConfigurationProperties(prefix = "framework.security")
public class SecurityConfig {
    @Getter @Setter
    private String[] noAuthUrls;
    @Value("${framework.security.jwt-support}")
    private boolean jwtSupport;
    public static final String LOGIN_SUCCESS="/loginSuccess";
    public static final String LOGIN_FAILURE="/loginFailure";
    public static final String LOGOUT_SUCCESS="/logoutSuccess";
    public static final String REQUIRE_AUTHENTICATION="/requireAuthentication";
    @Bean
    public AuthenticationManager authenticationManager(
            UserNamePasswordAuthenticationProvider userNamePasswordAuthenticationProvider
    ) {
        return new ProviderManager(userNamePasswordAuthenticationProvider);
    }
    @Bean
    @ConditionalOnProperty(name = "framework.security.jwt-support",havingValue = "true")
    public JwtFilter jwtFilter(){
        return new JwtFilter();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
       return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        if (this.jwtSupport){
            http.addFilterBefore(this.jwtFilter(), UsernamePasswordAuthenticationFilter.class);
            http.sessionManagement(sessionManagement -> {
                sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
            });
        }else{
            http.sessionManagement(Customizer.withDefaults());
        }

        http.cors(Customizer.withDefaults());//使用SpringMvc的跨域配置
        http.csrf(csrf -> csrf.disable());//禁用csrf保护(csrf:跨域请求伪造)
        http.httpBasic(basicConfig -> {
            basicConfig.disable();//禁用basic认证
        });
        http.formLogin(formLoginConfigurer -> {
            formLoginConfigurer.loginProcessingUrl("/userLogin");
            formLoginConfigurer.usernameParameter("username");
            formLoginConfigurer.passwordParameter("password");
            formLoginConfigurer.successHandler((request, response, authentication) -> {
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                request.setAttribute("authentication",authentication);
                request.getRequestDispatcher(LOGIN_SUCCESS).forward(request, response);
            });
            formLoginConfigurer.failureHandler((request, response, exception) -> {
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                request.setAttribute("error",exception.getMessage());
                request.getRequestDispatcher(LOGIN_FAILURE).forward(request, response);
            });
            formLoginConfigurer.authenticationDetailsSource(context -> {
                UserTokenDetail detail=new UserTokenDetail();
                detail.setLocale(context.getLocale());
                detail.setIpAddress(context.getRemoteAddr());
                return detail;
            });
        });
        http.logout(logoutConfigurer -> {
            logoutConfigurer.logoutUrl("/userLogout");
            logoutConfigurer.logoutSuccessHandler((request, response, authentication) -> {
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                request.setAttribute("authentication",authentication);
                request.getRequestDispatcher(LOGOUT_SUCCESS).forward(request, response);
            });
        });
        http.exceptionHandling(exception -> {
            exception.authenticationEntryPoint((request, response, authException) -> {
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                request.setAttribute("error",authException.getMessage());
                request.getRequestDispatcher(REQUIRE_AUTHENTICATION).forward(request, response);
            });
        });
        http.authorizeHttpRequests(authorizeRequests -> {
            PathPatternRequestMatcher.Builder mvc=PathPatternRequestMatcher.withDefaults();
            authorizeRequests.requestMatchers(this.noAuthUrls).permitAll();
            authorizeRequests.requestMatchers(
                mvc.matcher(LOGOUT_SUCCESS),
                mvc.matcher(LOGIN_FAILURE),
                mvc.matcher(REQUIRE_AUTHENTICATION),
                PathRequest.toStaticResources().atCommonLocations()//允许静态资源访问
            ).permitAll();
            authorizeRequests.anyRequest().authenticated();
        });
        return http.build();
    }
}
