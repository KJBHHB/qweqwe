package music.service.normal;

import document.api.IDocumentClient;
import music.persistence.IMusicLibraryPersistence;
import music.service.IMusicLibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service()
@Transactional(readOnly = true)
public class MusicLibraryService implements IMusicLibraryService {
    @Autowired
    private IMusicLibraryPersistence musicLibraryPersistence;
    @Autowired
    private IDocumentClient documentClient;
}
