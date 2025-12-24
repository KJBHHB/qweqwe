package music.persistence.normal;

import music.persistence.IAudiencePersistence;
import music.persistence.normal.repository.IAudienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AudiencePersistence implements IAudiencePersistence {
    @Autowired
    private IAudienceRepository audienceRepository;
}
