package com.app.eventservice.entity;

import com.app.eventservice.common.base.BaseUuidEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "bookings")
public class Booking extends BaseUuidEntity {
    private String customerName;
    private String customerEmail;
    private Integer ticketPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;
}
