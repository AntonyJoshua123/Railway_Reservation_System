package com.railway.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cancellations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cancellation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(name = "cancellation_date", nullable = false)
    private LocalDateTime cancellationDate;

    @Column(name = "refund_amount")
    private Double refundAmount;

    @Column(name = "cancellation_charges")
    private Double cancellationCharges;

    @Column(name = "refund_percentage")
    private Integer refundPercentage;

    @Enumerated(EnumType.STRING)
    @Column(name = "refund_status")
    @Builder.Default
    private RefundStatus refundStatus = RefundStatus.PENDING;

    @Column(length = 500)
    private String reason;

    @PrePersist
    protected void onCreate() {
        cancellationDate = LocalDateTime.now();
    }

    public enum RefundStatus { PENDING, PROCESSED, FAILED }
}
