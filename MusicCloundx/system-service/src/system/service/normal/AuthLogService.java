package system.service.normal;

import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.domain.AuthLog;
import system.persistence.IAuthLogPersistence;
import system.service.IAuthLogService;

import java.util.Date;

@Service()
@Transactional(readOnly = true)
public class AuthLogService implements IAuthLogService {
    @Autowired
    private IAuthLogPersistence authLogPersistence;
    @Override
    @Transactional(readOnly = false)
    public void addAuthLog(AuthLog authLog) {
        this.authLogPersistence.saveAuthLog(authLog);
    }

    @Override
    public DataPage<AuthLog> findAuthLog(AuthLog example, int pageNumber, int pageSize) {
        return this.authLogPersistence.findAuthLog(example,pageNumber,pageSize);
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteAuthLogBefore(Date date) {
        this.authLogPersistence.deleteAuthLogBefore(date);
    }
}
