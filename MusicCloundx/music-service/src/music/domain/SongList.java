package music.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "SongList")
@Table(name = "M_SONG_LIST")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("歌单")
public class SongList extends AuditEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="SONG_LIST_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String songListId;

    @Column(name="LIST_NAME",length = 100)
    @Comment("歌单名称")
    private String listName;
}
