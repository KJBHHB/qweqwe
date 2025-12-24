package music.persistence.normal.repository;

import music.domain.MusicLibrary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMusicLibraryRepository extends JpaRepository<MusicLibrary,String> {
}
