package ma.emsi.servicevoiture;

/**
 * Client OpenFeign vers SERVICE-CLIENT : le nom logique est resolu via Eureka
 * (aucune URL en dur, load-balancing par Spring Cloud LoadBalancer).
 */
@org.springframework.cloud.openfeign.FeignClient(name = "service-client")
public interface ClientFeignClient {

    @org.springframework.web.bind.annotation.GetMapping("/clients")
    java.util.List<java.util.Map<String, Object>> getAllClients();

    @org.springframework.web.bind.annotation.GetMapping("/clients/{id}")
    java.util.Map<String, Object> getClient(@org.springframework.web.bind.annotation.PathVariable("id") Long id);
}
