package com.company.taxi.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@JmixEntity
@Table(name = "RATE")
@Entity
public class Rate {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "TITLE", nullable = false)
    @Lob
    @NotNull
    private String title;

    @Column(name = "PRICE_KM", nullable = false)
    @NotNull
    private Integer price1km;

    @Column(name = "PRICE_MIN", nullable = false)
    @NotNull
    private Integer price1min;

    public Integer getPrice1min() {
        return price1min;
    }

    public void setPrice1min(Integer price1min) {
        this.price1min = price1min;
    }

    public Integer getPrice1km() {
        return price1km;
    }

    public void setPrice1km(Integer price1km) {
        this.price1km = price1km;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}