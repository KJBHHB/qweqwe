package system.task;

import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import system.service.IAuthLogService;

import java.util.Date;

@Component
public class AuthLogTask {
    @Value("${system.auth-log.retain-days}")
    private int retainDays;
    @Autowired
    private IAuthLogService authLogService;
    @Scheduled(cron = "${system.auth-log.task-cron}")
    public void authLogTask(){
        Date date = DateUtils.addDays(new Date(), -this.retainDays);
        this.authLogService.deleteAuthLogBefore(date);
    }
}
