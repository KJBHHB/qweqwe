package music.persistence.normal;

import music.persistence.ISingerPersistence;
import music.persistence.normal.repository.ISingerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class SingerPersistence implements ISingerPersistence {
    @Autowired
    private ISingerRepository singerRepository;
}
