package music.service.normal;

import music.persistence.IAudiencePersistence;
import music.service.IAudienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.api.ISystemClient;

@Service()
@Transactional(readOnly = true)
public class AudienceService implements IAudienceService {
    @Autowired
    private IAudiencePersistence audiencePersistence;
    @Autowired
    private ISystemClient systemClient;
}
