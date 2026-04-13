package com.railway.service;

import com.railway.model.Station;
import com.railway.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StationService {

    private final StationRepository stationRepository;

    public List<Station> findAll() {
        return stationRepository.findAll();
    }

    public Station findByCode(String code) {
        return stationRepository.findByCode(code)
                .orElseThrow(() -> new IllegalArgumentException("Station not found: " + code));
    }

    public Station save(Station station) {
        return stationRepository.save(station);
    }

    public void delete(Long id) {
        stationRepository.deleteById(id);
    }
}
