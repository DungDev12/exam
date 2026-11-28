package com.app.customerservice.common.base;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseUuidEntity extends AbstractAuditableEntity{

    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID uuid;
}
