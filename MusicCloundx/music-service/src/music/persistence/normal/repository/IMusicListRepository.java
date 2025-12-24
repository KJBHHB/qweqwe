package music.persistence.normal.repository;

import music.domain.MusicList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMusicListRepository extends JpaRepository<MusicList,String> {
}
