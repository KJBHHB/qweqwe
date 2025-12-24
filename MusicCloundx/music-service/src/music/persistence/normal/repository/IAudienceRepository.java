package music.persistence.normal.repository;

import music.domain.Audience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAudienceRepository extends JpaRepository<Audience,String> {
}
