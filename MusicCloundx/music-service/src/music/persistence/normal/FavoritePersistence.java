package music.persistence.normal;

import music.persistence.IFavoritePersistence;
import music.persistence.normal.repository.IMusicLibraryRepository;
import music.persistence.normal.repository.ISongListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class FavoritePersistence implements IFavoritePersistence {
    @Autowired
    private IMusicLibraryRepository musicLibraryRepository;
    @Autowired
    private ISongListRepository songListRepository;
}
