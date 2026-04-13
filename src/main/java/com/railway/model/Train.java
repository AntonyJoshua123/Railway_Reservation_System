package com.railway.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "trains")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "train_number", nullable = false, unique = true, length = 10)
    private String trainNumber;

    @Column(name = "train_name", nullable = false, length = 100)
    private String trainName;

    @Enumerated(EnumType.STRING)
    @Column(name = "train_type")
    private TrainType trainType;

    @Column(name = "total_seats_sleeper")
    private Integer totalSeatsSleeper;

    @Column(name = "total_seats_3ac")
    private Integer totalSeats3AC;

    @Column(name = "total_seats_2ac")
    private Integer totalSeats2AC;

    @Column(name = "total_seats_1ac")
    private Integer totalSeats1AC;

    @Column(name = "fare_sleeper")
    private Double fareSleeper;

    @Column(name = "fare_3ac")
    private Double fare3AC;

    @Column(name = "fare_2ac")
    private Double fare2AC;

    @Column(name = "fare_1ac")
    private Double fare1AC;

    private boolean active = true;

    @OneToMany(mappedBy = "train", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Schedule> schedules;

    @OneToMany(mappedBy = "train", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Route> routes;

    public enum TrainType {
        EXPRESS, SUPERFAST, RAJDHANI, SHATABDI, DURONTO, LOCAL
    }
}
