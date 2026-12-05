package ma.emsi.servicevoiture;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    private final VoitureRepository repository;
    private final ClientFeignClient clientFeign;

    public VoitureController(VoitureRepository repository, ClientFeignClient clientFeign) {
        this.repository = repository;
        this.clientFeign = clientFeign;
    }

    @GetMapping
    public List<Voiture> findAll() {
        return repository.findAll();
    }

    /** Appel inter-services via OpenFeign + Eureka. */
    @GetMapping("/{id}")
    public Map<String, Object> findById(@PathVariable Long id) {
        Voiture voiture = repository.findById(id).orElse(null);
        Map<String, Object> result = new HashMap<>();
        result.put("voiture", voiture);
        if (voiture != null) {
            result.put("client", clientFeign.getClient(voiture.getClientId()));
        }
        return result;
    }

    @GetMapping("/clients")
    public List<Map<String, Object>> clientsViaFeign() {
        return clientFeign.getAllClients();
    }

    @Configuration
    static class Seed {
        @Bean
        CommandLineRunner start(VoitureRepository repository) {
            return args -> {
                if (repository.count() == 0) {
                    repository.save(new Voiture(null, "Dacia", "Logan", "123-EMSI-1", 1L));
                    repository.save(new Voiture(null, "Renault", "Clio", "456-EMSI-2", 2L));
                    repository.save(new Voiture(null, "Peugeot", "208", "789-EMSI-3", 3L));
                }
                System.out.println("[service-voiture] " + repository.count() + " voitures en base");
            };
        }
    }
}
