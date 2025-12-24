package music.service.normal;

import music.persistence.ISingerPersistence;
import music.service.ISingerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.api.ISystemClient;

@Service()
@Transactional(readOnly = true)
public class SingerService implements ISingerService {
    @Autowired
    private ISingerPersistence singerPersistence;
    @Autowired
    private ISystemClient systemClient;
}
