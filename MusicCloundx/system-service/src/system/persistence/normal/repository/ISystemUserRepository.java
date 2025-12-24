package system.persistence.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import system.domain.SystemUser;

public interface ISystemUserRepository extends JpaRepository<SystemUser,String> {

    SystemUser getByUserName(String userName);

    Boolean existsByUserName(String userName);

    void deleteByUserNameIn(String[] usernames);

    @Query("update #{#entityName} as su set su.password=:password where su.userName=:username")
    @Modifying
    void updatePassword(@Param("username") String username,@Param("password") String encPassword);
}
