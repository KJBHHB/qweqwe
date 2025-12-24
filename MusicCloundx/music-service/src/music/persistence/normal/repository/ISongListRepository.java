package music.persistence.normal.repository;

import music.domain.SongList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISongListRepository extends JpaRepository<SongList,String> {
}
