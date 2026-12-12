package com.bulkflow.supply.platform.u20241f027.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20241f027.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "material_silos")
@Getter
@Setter
@NoArgsConstructor
public class MaterialSiloPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 9)
    private String siloCode;

    @Column(nullable = false, length = 50)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableAmount;

    @Column(nullable = false, length = 10)
    private String availableUnit;

    @Column
    private Long activeOrderId;

    @Version
    private Long version;
}
