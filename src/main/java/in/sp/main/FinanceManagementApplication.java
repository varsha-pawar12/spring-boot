package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "in.sp.main",
    "controller",
    "service",
    "repository",
    "entity",
    "dto"
})
public class FinanceManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(FinanceManagementApplication.class, args);
    }
}
