package ma.emsi.serviceclient;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository repository;

    public ClientController(ClientRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Client> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @Configuration
    static class Seed {
        @Bean
        CommandLineRunner start(ClientRepository repository) {
            return args -> {
                if (repository.count() == 0) {
                    repository.save(new Client(null, "ALAMI", "Karim", "karim@emsi.ma"));
                    repository.save(new Client(null, "BENNANI", "Sara", "sara@emsi.ma"));
                    repository.save(new Client(null, "EL FASSI", "Youssef", "youssef@emsi.ma"));
                }
                System.out.println("[service-client] " + repository.count() + " clients en base");
            };
        }
    }
}
