package music;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan({
    "music.domain"
})
@ComponentScan({
    "music.rest",
    "music.service",
    "music.persistence"
})
@EnableJpaRepositories({
    "music.persistence.normal.repository"
})
@MapperScan({
    "music.persistence.normal.mapper"
})
public class MusicConfig {
}
