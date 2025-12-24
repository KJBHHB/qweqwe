package system.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;

import java.io.Serializable;

import static commons.CommonsConstants.UUID_LENGTH;
import static system.domain.PermissionDefine.PERMISSION_CODE_LENGTH;
import static system.domain.SystemRole.ROLE_CODE_LENGTH;

/**
 * 角色和权限定义的对应关系
 */
@Entity(name = "Permission")
@Table(name = "T_PERMISSION",indexes = {
    @Index(name = "permissionCode_index",columnList = "PERMISSION_CODE"),
    @Index(name = "roleCode_index",columnList = "ROLE_CODE")
})
@Data
@Comment("角色和权限定义的对应关系")
public class Permission implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="PERMISSION_ID",length = UUID_LENGTH)
    @Comment("用户ID")
    private String permissionId;

    @Column(name="PERMISSION_CODE",length = PERMISSION_CODE_LENGTH)
    @Comment("权限定义编码")
    private String permissionCode;

    @Column(name="ROLE_CODE",length = ROLE_CODE_LENGTH)
    @Comment("角色编码")
    private String roleCode;
}
