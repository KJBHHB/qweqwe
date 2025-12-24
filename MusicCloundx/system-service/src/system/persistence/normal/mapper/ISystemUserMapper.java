package system.persistence.normal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import system.domain.SystemUser;

@Mapper
public interface ISystemUserMapper extends BaseMapper<SystemUser> {
}
