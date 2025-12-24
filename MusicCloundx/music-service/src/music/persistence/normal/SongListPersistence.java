package music.persistence.normal;

import music.persistence.ISongListPersistence;
import music.persistence.normal.repository.IMusicListRepository;
import music.persistence.normal.repository.ISongListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class SongListPersistence implements ISongListPersistence {
    @Autowired
    private IMusicListRepository musicListRepository;
    @Autowired
    private ISongListRepository songListRepository;
}
