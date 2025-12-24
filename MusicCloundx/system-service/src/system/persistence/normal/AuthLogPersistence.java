package system.persistence.normal;

import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;
import system.domain.AuthLog;
import system.persistence.IAuthLogPersistence;
import system.persistence.normal.repository.IAuthLogRepository;

import java.util.Date;
import java.util.List;

@Repository
public class AuthLogPersistence implements IAuthLogPersistence {
    @Autowired
    private IAuthLogRepository authLogRepository;
    @Override
    public void saveAuthLog(AuthLog authLog) {
        this.authLogRepository.save(authLog);
    }

    @Override
    public DataPage<AuthLog> findAuthLog(AuthLog example, int pageNumber, int pageSize) {
        Sort sort=Sort.by(Sort.Direction.DESC,"authTime");//排序
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize,sort);//分页
        Example ex= Example.of(example, ExampleMatcher.matchingAll().withIgnoreNullValues().withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING));
        Page<AuthLog> data= this.authLogRepository.findAll(ex,pageable);
        List<AuthLog> content=data.getContent();//查询结果
        long totalCount=data.getTotalElements();//总条数
        return DataPage.createDataPage(content,pageNumber,pageSize,totalCount);
    }

    @Override
    public void deleteAuthLogBefore(Date date) {
        this.authLogRepository.deleteByAuthTimeBefore(date);
    }
}
