package com.company.taxi.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@JmixEntity
@Table(name = "TAXI_ORDER", indexes = {
        @Index(name = "IDX_TAXI_ORDER_ID_PASSENGER", columnList = "ID_PASSENGER"),
        @Index(name = "IDX_TAXI_ORDER_ID_DRIVER", columnList = "ID_DRIVER"),
        @Index(name = "IDX_TAXI_ORDER_CAR_VIN_NUMBER", columnList = "CAR_VIN_NUMBER"),
        @Index(name = "IDX_TAXI_ORDER_ID_RATE", columnList = "ID_RATE")
})
@Entity
public class TaxiOrder {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @JoinColumn(name = "ID_PASSENGER", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Passenger passenger;

    @JoinColumn(name = "ID_DRIVER", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Driver driver;

    @JoinColumn(name = "CAR_VIN_NUMBER", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Car car;

    @Column(name = "STARTING_POINT", nullable = false)
    @Lob
    @NotNull
    private String startingPoint;

    @Column(name = "END_POINT", nullable = false)
    @Lob
    @NotNull
    private String endPoint;

    @Column(name = "TRAVEL_DATE", nullable = false)
    @NotNull
    private LocalDateTime travelDate;

    @Column(name = "TRAVEL_TIME", nullable = false)
    @NotNull
    private LocalTime travelTime;

    @Column(name = "PAYMENT", nullable = false)
    @NotNull
    private String payment;

    @Column(name = "STATUS", nullable = false)
    @NotNull
    private String status;

    @JoinColumn(name = "ID_RATE", nullable = false)
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Rate rate;

    @Column(name = "COST", nullable = false)
    @NotNull
    private Integer cost;

    @Column(name = "RATING_PASSENGER")
    private Integer ratingPassenger;

    @Column(name = "RATING_DRIVER")
    private Integer ratingDriver;

    public Integer getRatingDriver() {
        return ratingDriver;
    }

    public void setRatingDriver(Integer ratingDriver) {
        this.ratingDriver = ratingDriver;
    }

    public Integer getRatingPassenger() {
        return ratingPassenger;
    }

    public void setRatingPassenger(Integer ratingPassenger) {
        this.ratingPassenger = ratingPassenger;
    }

    public Integer getCost() {
        return cost;
    }

    public void setCost(Integer cost) {
        this.cost = cost;
    }

    public Rate getRate() {
        return rate;
    }

    public void setRate(Rate rate) {
        this.rate = rate;
    }

    public StatusType getStatus() {
        return status == null ? null : StatusType.fromId(status);
    }

    public void setStatus(StatusType status) {
        this.status = status == null ? null : status.getId();
    }

    public PaymentType getPayment() {
        return payment == null ? null : PaymentType.fromId(payment);
    }

    public void setPayment(PaymentType payment) {
        this.payment = payment == null ? null : payment.getId();
    }

    public LocalTime getTravelTime() {
        return travelTime;
    }

    public void setTravelTime(LocalTime travelTime) {
        this.travelTime = travelTime;
    }

    public LocalDateTime getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDateTime travelDate) {
        this.travelDate = travelDate;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public String getStartingPoint() {
        return startingPoint;
    }

    public void setStartingPoint(String startingPoint) {
        this.startingPoint = startingPoint;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}