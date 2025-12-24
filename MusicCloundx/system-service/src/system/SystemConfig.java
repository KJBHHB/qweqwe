package system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EntityScan({
    "system.domain"
})
@ComponentScan({
    "system.rest",
    "system.service",
    "system.persistence",
    "system.runner",
    "system.message",
    "system.task"
})
@EnableJpaRepositories({
    "system.persistence.normal.repository"
})
@MapperScan({
    "system.persistence.normal.mapper"
})
public class SystemConfig {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
