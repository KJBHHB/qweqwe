package music.service.normal;

import music.persistence.IFavoritePersistence;
import music.service.IFavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service()
@Transactional(readOnly = true)
public class FavoriteService implements IFavoriteService {
    @Autowired
    private IFavoritePersistence favoritePersistence;
}
