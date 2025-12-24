package system.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.Formula;

import java.io.Serializable;
import java.util.Date;
import java.util.Locale;

import static commons.CommonsConstants.USER_NAME_LENGTH;
import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "AuthLog")
@Table(name = "T_AUTH_LOG")
@Data
@Comment("认证日志")
public class AuthLog implements Serializable {
    public static enum AuthType{login,logout}
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="AUTH_ID",length = UUID_LENGTH)
    @Comment("日志ID")
    private String authId;

    @Column(name="USER_NAME",length = USER_NAME_LENGTH)
    @Comment("用户名")
    private String userName;

    @Formula("(SELECT U.FULL_NAME FROM T_SYSTEM_USER U WHERE U.USER_NAME=USER_NAME)")
    private String fullName;

    @Column(name="IP_ADDRESS",length = 20)
    @Comment("IP地址")
    private String ipAddress;

    @Column(name="LOCALE",length = 20)
    @Comment("locale")
    private Locale locale;

    @Column(name="SUCCESS")
    @Comment("成功/失败")
    private Boolean success;

    @Column(name="AUTH_TYPE")
    @Enumerated(EnumType.ORDINAL)
    @Comment("操作类型")
    private AuthType authType;

    @Column(name="AUTH_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    @Comment("认证时间")
    private Date authTime;

    @Column(name = "MESSAGE")
    @Basic
    @Lob
    @Comment("认证结果")
    private String message;
}
