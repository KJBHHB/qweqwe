package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.domain.AuthLog;

import java.util.Date;

public interface IAuthLogRepository extends JpaRepository<AuthLog,String> {
    void deleteByAuthTimeBefore(Date date);
}
