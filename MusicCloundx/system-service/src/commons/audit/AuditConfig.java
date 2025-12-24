package commons.audit;

import com.alibaba.cloud.commons.lang.StringUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Optional;

@Configuration
@EnableJpaAuditing
public class AuditConfig {
    @Bean
    public AuditorAware<String> getAuditorAware() {
        return () -> {
            //SecurityContext securityContext = SecurityContextHolder.getContext();
            ServletRequestAttributes requestAttributes= (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (requestAttributes==null || requestAttributes.getRequest()==null) return Optional.empty();
            String authUser=requestAttributes.getRequest().getHeader("Authorization-UserName");
            return StringUtils.isBlank(authUser)?Optional.empty():Optional.of(authUser);
        };
    }
}
