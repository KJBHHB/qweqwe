package system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.Map;

import static commons.CommonsConstants.USER_NAME_LENGTH;
import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "SystemUser")
@Table(name = "T_SYSTEM_USER",indexes = {
     @Index(name = "userName",columnList = "USER_NAME")
})
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("系统用户")
public class SystemUser extends AuditEntity {
    public static enum Gender{male,female};
    @Id
    @TableId(type = IdType.ASSIGN_UUID)
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="USER_ID",length = UUID_LENGTH)
    @Comment("用户ID")
    private String userId;

    @Column(name="USER_NAME",length = USER_NAME_LENGTH)
    @Comment("用户名")
    private String userName;

    @Column(name="FULL_NAME",length = 30)
    @Comment("用户名")
    private String fullName;

    @Column(name="PASSWORD",length = 100)
    @Comment("用户密码")
    private String password;

    @Column(name="ACTIVATED")
    @Comment("用户激活状态")
    private Boolean activated;

    @Column(name="HEIGHT")
    @Comment("用户身高")
    private Float height;

    @Column(name="BIRTHDAY")
    @Temporal(TemporalType.DATE)
    @Comment("出生日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthday;

    @Column(name="GENDER")
    @Enumerated(EnumType.ORDINAL)
    @Comment("性别")
    private Gender gender;

    @Column(name = "REMARK")
    @Basic
    @Lob
    @Comment("备注")
    private String remark;

    @Column(name = "PROFILE_TYPE",length = 100)
    private String profileType;

    @Column(name = "PROFILE")
    @JdbcTypeCode( SqlTypes.JSON )
    private Map<String,String> profile;
}
