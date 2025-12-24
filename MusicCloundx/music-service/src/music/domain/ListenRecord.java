package music.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;
import java.io.Serializable;
import java.util.Date;

import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "ListenRecord")
@Table(name = "M_LISTEN_RECORD")
@Data
@Comment("收听记录")
public class ListenRecord implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="RECORD_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String recordId;

    @Column(name="SONG_ID",length = UUID_LENGTH)
    @Comment("歌曲ID")
    private String songId;

    @Column(name="RECORD_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    @Comment("收听时间")
    private Date recordTime;
}
