package in.ac.kce.icecreamserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class IceCreamServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(IceCreamServerApplication.class, args);
    }

}
