package system.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;

import java.io.Serializable;

import static commons.CommonsConstants.USER_NAME_LENGTH;
import static commons.CommonsConstants.UUID_LENGTH;
import static system.domain.SystemRole.ROLE_CODE_LENGTH;

/**
 * 用户关联的角色
 */
@Entity(name = "UserRole")
@Table(name = "T_USER_ROLE",indexes = {
    @Index(name = "userName_index",columnList = "USER_NAME"),
    @Index(name = "roleCode_index",columnList = "ROLE_CODE")
})
@Data
@Comment("用户关联的角色")
public class UserRole implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="USER_ROLE_ID",length = UUID_LENGTH)
    @Comment("用户ID")
    private String userRoleId;

    @Column(name="USER_NAME",length = USER_NAME_LENGTH)
    @Comment("用户名")
    private String userName;

    @Column(name="ROLE_CODE",length = ROLE_CODE_LENGTH)
    @Comment("角色编码")
    private String roleCode;
}
