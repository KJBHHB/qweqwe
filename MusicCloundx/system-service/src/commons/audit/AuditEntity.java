package commons.audit;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Comment;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.util.Date;

import static commons.CommonsConstants.USER_NAME_LENGTH;

@MappedSuperclass
@EntityListeners({
     AuditingEntityListener.class
})
@Data
public class AuditEntity implements Serializable {
    public static final String CREATED_DATE="createdDate";
    public static final String LAST_MODIFIED_DATE="lastModifiedDate";
    public static final String CREATED_USER_NAME="createdUserName";
    public static final String LAST_MODIFIED_USER_NAME="lastModifiedUserName";
    public static final String[] PROPERTY_NAMES=new String[]{
        CREATED_DATE,
        LAST_MODIFIED_DATE,
        CREATED_USER_NAME,
        LAST_MODIFIED_USER_NAME
    };
    @CreatedDate
    @Column(name="CREATED_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    @Comment("创建时间")
    private Date createdDate;

    @LastModifiedDate
    @Column(name="LAST_MODIFIED_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    @Comment("修改时间")
    private Date lastModifiedDate;

    @CreatedBy
    @Column(name="CREATED_USER_NAME",length = USER_NAME_LENGTH)
    @Comment("创建用户名")
    private String createdUserName;

    @LastModifiedBy
    @Column(name="LAST_MODIFIED_USER_NAME",length = USER_NAME_LENGTH)
    @Comment("最后修改用户名")
    private String lastModifiedUserName;
}
