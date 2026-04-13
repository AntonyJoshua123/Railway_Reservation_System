package com.railway.service;

import com.railway.dto.TrainDto;
import com.railway.model.Train;
import com.railway.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainService {

    private final TrainRepository trainRepository;

    public List<Train> findAll() {
        return trainRepository.findAll();
    }

    public List<Train> findAllActive() {
        return trainRepository.findByActiveTrue();
    }

    public Train findById(Long id) {
        return trainRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Train not found: " + id));
    }

    @Transactional
    public Train save(TrainDto dto) {
        if (dto.getId() == null && trainRepository.existsByTrainNumber(dto.getTrainNumber())) {
            throw new IllegalArgumentException("Train number already exists");
        }
        Train train = dto.getId() != null ? trainRepository.findById(dto.getId())
                .orElse(new Train()) : new Train();

        train.setTrainNumber(dto.getTrainNumber());
        train.setTrainName(dto.getTrainName());
        train.setTrainType(dto.getTrainType());
        train.setTotalSeatsSleeper(dto.getTotalSeatsSleeper());
        train.setTotalSeats3AC(dto.getTotalSeats3AC());
        train.setTotalSeats2AC(dto.getTotalSeats2AC());
        train.setTotalSeats1AC(dto.getTotalSeats1AC());
        train.setFareSleeper(dto.getFareSleeper());
        train.setFare3AC(dto.getFare3AC());
        train.setFare2AC(dto.getFare2AC());
        train.setFare1AC(dto.getFare1AC());
        train.setActive(dto.isActive());

        return trainRepository.save(train);
    }

    @Transactional
    public void delete(Long id) {
        Train train = findById(id);
        train.setActive(false);
        trainRepository.save(train);
    }

    public TrainDto toDto(Train train) {
        TrainDto dto = new TrainDto();
        dto.setId(train.getId());
        dto.setTrainNumber(train.getTrainNumber());
        dto.setTrainName(train.getTrainName());
        dto.setTrainType(train.getTrainType());
        dto.setTotalSeatsSleeper(train.getTotalSeatsSleeper());
        dto.setTotalSeats3AC(train.getTotalSeats3AC());
        dto.setTotalSeats2AC(train.getTotalSeats2AC());
        dto.setTotalSeats1AC(train.getTotalSeats1AC());
        dto.setFareSleeper(train.getFareSleeper());
        dto.setFare3AC(train.getFare3AC());
        dto.setFare2AC(train.getFare2AC());
        dto.setFare1AC(train.getFare1AC());
        dto.setActive(train.isActive());
        return dto;
    }
}
