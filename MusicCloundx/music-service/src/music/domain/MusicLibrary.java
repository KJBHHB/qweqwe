package music.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import commons.audit.AuditEntity;
import document.domain.DocumentFile;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.Formula;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "MusicLibrary")
@Table(name = "M_MUSIC_LIBRARY")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("曲库")
public class MusicLibrary extends AuditEntity {
    public static enum MusicStatus{online,offline};
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="SONG_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String songId;

    @Column(name="SINGER_ID",length = UUID_LENGTH)
    @Comment("歌手ID")
    private String singerId;

    @Column(name="SONG_NAME",length = 100)
    @Comment("歌曲名")
    private String songName;

    @Formula("(SELECT U.SINGER_NAME FROM M_SINGER U WHERE U.SINGER_ID=SINGER_ID)")
    private String singerName;

    @Column(name="PUBLISH_DATE")
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Comment("发行日期")
    private Date publishDate;

    @Column(name="SONG_FILE")
    @Basic(fetch=FetchType.EAGER)
    @Lob
    private DocumentFile songFile;

    @Column(name="MUSIC_STATUS")
    @Enumerated(EnumType.ORDINAL)
    @Comment("上线状态")
    private MusicStatus musicStatus;
}
