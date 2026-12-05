# TP 20 — Architecture Micro-services avec RestTemplate

Consommation inter-services avec **RestTemplate `@LoadBalanced`** et résolution des noms logiques par **Eureka**.

## Eureka — services enregistrés

![Eureka](screenshots/01-eureka.png)

## Appels RestTemplate (agrégation client + voitures)

![RestTemplate](screenshots/02-resttemplate-calls.png)

## Modules

| Module | Port | Rôle |
|---|---|---|
| `eureka-server` | 9761 | registre de services |
| `service-client` | 8188 | CRUD clients (H2) |
| `service-voiture` | 8189 | voitures (appel client via Feign) |
| `service-resttemplate` | 8190 | **consommateur RestTemplate** |

```java
@Bean
@LoadBalanced
public RestTemplate restTemplate() { return new RestTemplate(); }

restTemplate.getForObject("http://service-client/clients/" + id, Map.class);
```

| Endpoint (8190) | Description |
|---|---|
| `/agence/clients` | liste des clients via RestTemplate |
| `/agence/clients/{id}` | un client |
| `/agence/voitures/{id}` | une voiture |
| `/agence/dossier/{clientId}` | agrégation client + voitures (2 appels) |

## Démarrage

```bash
mvn clean package
java -jar eureka-server/target/eureka-server.jar            # 9761
java -jar service-client/target/service-client.jar          # 8188
java -jar service-voiture/target/service-voiture.jar        # 8189
java -jar service-resttemplate/target/service-resttemplate.jar  # 8190

curl http://localhost:8190/agence/dossier/1
```
