package document;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EntityScan({
    "document.domain"
})
@EnableMongoRepositories({
    "document.persistence.mongo.repository"
})
@ComponentScan({
    "document.persistence",
    "document.service",
    "document.rest"
})
public class DocumentConfig {
}
