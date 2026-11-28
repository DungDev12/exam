package com.app.eventservice.entity;

import com.app.eventservice.common.base.BaseLongEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "events")
public class Event extends BaseLongEntity {
    private String eventName;
    private String description;
    private String address;

    private Integer availableSeats;

    @Builder.Default
    private Integer ticketPrice = 0;

    @OneToMany(mappedBy = "event")
    private List<Booking> bookings;
}
