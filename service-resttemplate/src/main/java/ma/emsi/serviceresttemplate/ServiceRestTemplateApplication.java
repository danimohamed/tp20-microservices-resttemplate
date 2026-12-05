package ma.emsi.serviceresttemplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/**
 * TP20 : microservice consommateur appele par RestTemplate.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ServiceRestTemplateApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceRestTemplateApplication.class, args);
    }

    /** RestTemplate avec load-balancing client-side (resolution du nom logique via Eureka). */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
