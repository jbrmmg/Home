package com.jbrmmg.home.data;

import com.jbrmmg.home.data.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface RouteRepository extends JpaRepository<Route,String> {
    @Query("SELECT MAX(r.stops) FROM Route r")
    Optional<Integer> findMaxStops();
}
