package music.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.Formula;

import static commons.CommonsConstants.UUID_LENGTH;

@Entity(name = "MusicList")
@Table(name = "M_MUSIC_LIST")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("曲目")
public class MusicList extends AuditEntity {
    public static enum MusicListType{pub,pri}
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="MUSIC_LIST_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String musicListId;

    @Column(name="SONG_ID",length = UUID_LENGTH)
    @Comment("歌曲ID")
    private String songId;

    @Formula("(SELECT U.SONG_NAME FROM M_MUSIC_LIBRARY U WHERE U.SONG_ID=SONG_ID)")
    private String songName;

    @Column(name="SONG_LIST_ID",length = UUID_LENGTH)
    @Comment("歌单ID")
    private String songListId;

    @Column(name="MUSIC_LIST_TYPE")
    @Enumerated(EnumType.ORDINAL)
    @Comment("歌单类型")
    private MusicListType musicListType;
}
