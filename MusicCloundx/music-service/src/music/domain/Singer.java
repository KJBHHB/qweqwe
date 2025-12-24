package music.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.USER_NAME_LENGTH;
import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "Singer")
@Table(name = "M_SINGER")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("歌手")
public class Singer extends AuditEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="SINGER_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String singerId;

    @Column(name="USER_NAME",length = USER_NAME_LENGTH)
    @Comment("用户名")
    private String userName;

    @Column(name="SINGER_NAME",length = 50)
    @Comment("歌手名")
    private String singerName;
}
