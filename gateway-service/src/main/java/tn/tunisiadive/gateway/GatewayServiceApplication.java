package tn.tunisiadive.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServiceApplication {
    // Eureka fournit les adresses à partir du nom dans l'URL.
    @Bean
    DiscoveryClientRouteDefinitionLocator locator(ReactiveDiscoveryClient client,
                                                   DiscoveryLocatorProperties properties) {
        return new DiscoveryClientRouteDefinitionLocator(client, properties);
    }

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
