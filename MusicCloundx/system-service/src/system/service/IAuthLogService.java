package system.service;

import commons.data.DataPage;
import system.domain.AuthLog;

import java.util.Date;

public interface IAuthLogService {
    void addAuthLog(AuthLog authLog);

    DataPage<AuthLog> findAuthLog(AuthLog authLog, int pageNumber, int pageSize);

    void deleteAuthLogBefore(Date date);
}
