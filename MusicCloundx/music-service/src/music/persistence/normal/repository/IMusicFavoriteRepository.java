package music.persistence.normal.repository;

import music.domain.MusicFavorite;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMusicFavoriteRepository extends JpaRepository<MusicFavorite,String> {
}
