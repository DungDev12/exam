package com.app.customerservice.entity;

import com.app.customerservice.common.base.BaseUuidEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "customers")
public class Customer extends BaseUuidEntity {

    @Column(unique = false, nullable = false,name = "full_name")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    private String email;

    private List<Long> bookedEvents;

}
