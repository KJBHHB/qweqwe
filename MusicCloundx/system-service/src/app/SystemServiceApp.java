package app;

import commons.audit.AuditConfig;
import commons.mvc.MvcConfig;
import document.DocumentConfig;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import system.SystemConfig;

import java.text.MessageFormat;
import java.util.Date;

@SpringBootApplication
@Import({
     MvcConfig.class,
     AuditConfig.class,
     SystemConfig.class,
     DocumentConfig.class
})
@EnableAsync(proxyTargetClass=true)
@EnableScheduling
@EnableCaching
public class SystemServiceApp implements ApplicationRunner, ApplicationContextAware {
    private ApplicationContext applicationContext;
    @Value("${spring.application.name}")
    private String applicationName;
    public static void main(String[] args) {
        System.setProperty("nacos.logging.default.config.enabled","false");
        System.setProperty("spring.amqp.deserialization.trust.all","true");
        SpringApplication.run(SystemServiceApp.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Date date = new Date(System.currentTimeMillis());
        String serverPort = this.applicationContext.getEnvironment().getProperty("server.port");
        String format="{0} started at {1} on port:{2}";
        String tip = MessageFormat.format(format, this.applicationName,
                DateFormatUtils.format(date, "yyyy-MM-dd HH:mm:ss:SSS"), serverPort);
        System.out.println(tip);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext=applicationContext;
    }
}
