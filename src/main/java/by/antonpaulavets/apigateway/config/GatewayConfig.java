package by.antonpaulavets.apigateway.config;


import by.antonpaulavets.apigateway.filter.JwtAuthenticationFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.WebFilter;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("auth-service", r -> r.path("/auth/**")
                        .uri("http://authenticationservice:8081"))

                .route("user-service", r -> r.path("/users/**")
                        .uri("http://userservice:8080"))

                .route("order-service", r -> r.path("/orders/**")
                        .uri("http://orderservice:8082"))

                .build();
    }
}