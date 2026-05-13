package com.company.taxi.entity;

import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDeleteInverse;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@JmixEntity
@Table(name = "CAR", indexes = {
        @Index(name = "IDX_CAR_RATE", columnList = "ID_RATE"),
        @Index(name = "IDX_CAR_ID_COLOR", columnList = "ID_COLOR"),
        @Index(name = "IDX_CAR_ID_MODEL", columnList = "ID_MODEL")
})
@Entity
public class Car {
    @Column(name = "VIN_NUMBER", nullable = false, length = 17)
    @NotNull
    @Id
    private String vinNumber;

    @JoinColumn(name = "ID_RATE", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Rate rate;

    @InstanceName
    @Column(name = "GOSNUM", nullable = false, length = 9)
    @NotNull
    private String gosnum;

    @Column(name = "YEAR_PROD", nullable = false)
    @NotNull
    private Integer yearProd;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "ID_COLOR", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Color color;

    @OnDeleteInverse(DeletePolicy.CASCADE)
    @JoinColumn(name = "ID_MODEL", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Model model;

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Rate getRate() {
        return rate;
    }

    public void setRate(Rate rate) {
        this.rate = rate;
    }

    public Integer getYearProd() {
        return yearProd;
    }

    public void setYearProd(Integer yearProd) {
        this.yearProd = yearProd;
    }

    public String getGosnum() {
        return gosnum;
    }

    public void setGosnum(String gosnum) {
        this.gosnum = gosnum;
    }

    public String getVinNumber() {
        return vinNumber;
    }

    public void setVinNumber(String vinNumber) {
        this.vinNumber = vinNumber;
    }

}