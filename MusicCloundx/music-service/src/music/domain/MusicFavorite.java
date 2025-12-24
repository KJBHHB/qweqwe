package music.domain;

import commons.audit.AuditEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.Comment;

import static commons.CommonsConstants.UUID_LENGTH;

/**
 * 收藏
 */
@Entity(name = "MusicFavorite")
@Table(name = "M_MUSIC_FAVORITE")
@EqualsAndHashCode(callSuper=false)
@Data
@Comment("收藏")
public class MusicFavorite extends AuditEntity {
    public static enum FavoriteType {music,songList}
    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    @Column(name="FAVORITE_ID",length = UUID_LENGTH)
    @Comment("ID")
    private String favoriteId;

    @Column(name="AUDIENCE_ID",length = UUID_LENGTH)
    @Comment("听众ID")
    private String audienceId;

    @Column(name="SONG_ID",length = UUID_LENGTH)
    @Comment("歌曲ID")
    private String songId;

    @Column(name="MUSIC_LIST_ID",length = UUID_LENGTH)
    @Comment("歌单ID")
    private String musicListId;

    @Column(name="FAVORITE_TYPE")
    @Enumerated(EnumType.ORDINAL)
    @Comment("收藏类别")
    private FavoriteType favoriteType;
}
