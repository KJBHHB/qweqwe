package system.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.UUID_LENGTH;

/**
 * 权限定义
 */
@Entity(name = "PermissionDefine")
@Table(name = "T_PERMISSION_DEFINE",indexes = {
    @Index(name = "permissionCode_index",columnList = "PERMISSION_CODE")
})
@Data
@Comment("权限定义")
public class PermissionDefine extends AuditEntity {
    public static enum PermissionType{menu,button}
    public static final int PERMISSION_CODE_LENGTH=20;
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="PERMISSION_DEFINE_ID",length = UUID_LENGTH)
    @Comment("用户ID")
    private String permissionDefineId;

    @Column(name="PERMISSION_CODE",length = PERMISSION_CODE_LENGTH)
    @Comment("权限定义编码")
    private String permissionCode;

    @Column(name="PERMISSION_LABEL",length = 50)
    @Comment("权限定义说明")
    private String permissionLabel;

    @Column(name="PERMISSION_TYPE")
    @Enumerated(EnumType.ORDINAL)
    @Comment("权限类型")
    private PermissionType permissionType;
}
