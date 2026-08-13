package com.ewallet.gateway.repository;

import com.ewallet.gateway.entity.RouteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.util.RouteMatcher;

import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends JpaRepository<RouteEntity, Integer> {

    List<RouteEntity> findByActive(boolean active);

}
