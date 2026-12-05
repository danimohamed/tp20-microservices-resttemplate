package ma.emsi.serviceresttemplate;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Appels inter-services via RestTemplate @LoadBalanced vers SERVICE- CLIENT.
 */
@RestController
@RequestMapping("/agence")
public class AgenceController {

    private static final String SERVICE_CLIENT = "http://service-client";
    private static final String SERVICE_VOITURE = "http://service-voiture";

    private final RestTemplate restTemplate;

    public AgenceController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/clients")
    public List<Map<String, Object>> clients() {
        ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                SERVICE_CLIENT + "/clients", HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String, Object>>>() { });
        return response.getBody();
    }

    @GetMapping("/clients/{id}")
    public Map<String, Object> client(@PathVariable Long id) {
        return restTemplate.getForObject(SERVICE_CLIENT + "/clients/" + id, Map.class);
    }

    @GetMapping("/voitures/{id}")
    public Map<String, Object> voiture(@PathVariable Long id) {
        return restTemplate.getForObject(SERVICE_VOITURE + "/voitures/" + id, Map.class);
    }

    /** Agregation : client + ses voitures via deux appels RestTemplate. */
    @GetMapping("/dossier/{clientId}")
    public Map<String, Object> dossier(@PathVariable Long clientId) {
        Object client = restTemplate.getForObject(SERVICE_CLIENT + "/clients/" + clientId, Map.class);
        ResponseEntity<List<Map<String, Object>>> voitures = restTemplate.exchange(
                SERVICE_VOITURE + "/voitures", HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Map<String, Object>>>() { });
        Map<String, Object> dossier = new HashMap<>();
        dossier.put("client", client);
        dossier.put("voitures", voitures.getBody() == null ? List.of() : voitures.getBody().stream()
                .filter(v -> String.valueOf(clientId).equals(String.valueOf(v.get("clientId"))))
                .toList());
        return dossier;
    }
}
