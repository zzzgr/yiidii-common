package cn.yiidii.demo;

import cn.yiidii.framework.config.SaTokenConfiguration;
import cn.yiidii.framework.config.ThreadPoolConfig;
import cn.yiidii.framework.web.exception.GlobalExceptionHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({
        GlobalExceptionHandler.class,
        SaTokenConfiguration.class,
        ThreadPoolConfig.class
})
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}
