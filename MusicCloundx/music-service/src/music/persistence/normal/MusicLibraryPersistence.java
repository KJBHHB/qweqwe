package music.persistence.normal;

import music.persistence.IMusicLibraryPersistence;
import music.persistence.normal.repository.IMusicLibraryRepository;
import music.persistence.normal.repository.ISingerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MusicLibraryPersistence implements IMusicLibraryPersistence {
    @Autowired
    private ISingerRepository singerRepository;
    @Autowired
    private IMusicLibraryRepository musicLibraryRepository;
}
