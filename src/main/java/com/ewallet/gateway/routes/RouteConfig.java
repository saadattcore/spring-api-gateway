package com.ewallet.gateway.routes;

import com.ewallet.gateway.entity.RouteEntity;
import com.ewallet.gateway.repository.RouteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.gateway.support.NotFoundException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Optional;

@Configuration
public class RouteConfig {

    private final RouteRepository routeRepository;

    public RouteConfig(RouteRepository repo) {

        this.routeRepository = repo;
    }

    @Bean
    public RouteLocator routeBuilder(RouteLocatorBuilder builder) {

        List<RouteEntity> dbRoutes = routeRepository
                .findByActive(true);

        if (dbRoutes.isEmpty())
            throw new NotFoundException("No active route found");


        RouteLocatorBuilder.Builder rootBuilder = builder.routes();

        dbRoutes.forEach(dbRoute -> {

            rootBuilder
                    .route(route ->
                            route.path(dbRoute.getRoutePath())
                                    .uri(dbRoute.getRedirectUrl())
                    );
        });


        return rootBuilder.build();

    }
}
