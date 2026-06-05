package jagat.dev.employeemanagementsystem;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@Slf4j
@EnableMongoAuditing
public class EmployeeManagementSystemApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(EmployeeManagementSystemApplication.class, args);
        ConfigurableEnvironment environment = context.getEnvironment();
        log.info("Active profiles: {}", (Object) environment.getActiveProfiles());
       // System.out.println(System.getenv("MONGO_URI"));
    }

}
