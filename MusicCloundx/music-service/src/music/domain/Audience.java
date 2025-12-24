package music.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.USER_NAME_LENGTH;
import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "Audience")
@Table(name = "M_AUDIENCE")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("听众")
public class Audience extends AuditEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="AUDIENCE_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String audienceId;

    @Column(name="USER_NAME",length = USER_NAME_LENGTH)
    @Comment("用户名")
    private String userName;
}
