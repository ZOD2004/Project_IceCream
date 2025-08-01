package in.ac.kce.icecreamorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "in.ac.kce.icecreamorder.Feign")
public class IceCreamOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(IceCreamOrderApplication.class, args);
    }

}
