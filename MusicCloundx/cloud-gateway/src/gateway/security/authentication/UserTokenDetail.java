package gateway.security.authentication;

import lombok.Data;
import system.domain.SystemUser;

import java.io.Serializable;
import java.util.Locale;
@Data
public class UserTokenDetail implements Serializable {
    private String ipAddress;
    private Locale locale;
    private String accessToken;
    private SystemUser user;
}
