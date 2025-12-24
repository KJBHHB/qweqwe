package music.persistence.normal.repository;

import music.domain.Singer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISingerRepository extends JpaRepository<Singer,String> {
}
