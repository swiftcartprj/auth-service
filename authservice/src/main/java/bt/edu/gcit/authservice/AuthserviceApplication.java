package bt.edu.gcit.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

// Adding (exclude) helps us bypass Security login screens while testing database connection
@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class AuthserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthserviceApplication.class, args);
    }
}