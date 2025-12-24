package music.service.normal;

import music.persistence.ISongListPersistence;
import music.service.ISongListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service()
@Transactional(readOnly = true)
public class SongListService implements ISongListService {
    @Autowired
    private ISongListPersistence songListPersistence;
}
