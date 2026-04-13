package com.railway.repository;

import com.railway.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {
    List<Route> findByTrainIdOrderByStopNumber(Long trainId);
    void deleteByTrainId(Long trainId);
}
