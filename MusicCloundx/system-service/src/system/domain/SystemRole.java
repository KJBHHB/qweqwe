package system.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.UUID_LENGTH;

/**
 * 角色定义
 */
@Entity(name = "SystemRole")
@Table(name = "T_SYSTEM_ROLE",indexes = {
    @Index(name = "roleCode_index",columnList = "ROLE_CODE")
})
@Data
@Comment("角色定义")
public class SystemRole extends AuditEntity {
    public static final int ROLE_CODE_LENGTH=20;

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="ROLE_ID",length = UUID_LENGTH)
    @Comment("角色ID")
    private String roleId;

    @Column(name="ROLE_CODE",length = ROLE_CODE_LENGTH)
    @Comment("角色编码")
    private String roleCode;

    @Column(name="ROLE_LABEL",length = 50)
    @Comment("角色名称")
    private String roleLabel;
}
