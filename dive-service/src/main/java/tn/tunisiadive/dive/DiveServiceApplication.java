package tn.tunisiadive.dive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DiveServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiveServiceApplication.class, args);
    }
}
