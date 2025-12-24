package system.persistence;

import commons.data.DataPage;
import system.domain.AuthLog;

import java.util.Date;

public interface IAuthLogPersistence {
    void saveAuthLog(AuthLog authLog);

    DataPage<AuthLog> findAuthLog(AuthLog example, int pageNumber, int pageSize);

    void deleteAuthLogBefore(Date date);
}
