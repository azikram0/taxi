package com.company.taxi.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@JmixEntity
@Table(name = "PASSENGER")
@Entity
public class Passenger {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "SURNAME", nullable = false, length = 15)
    @NotNull
    private String surname;

    @Column(name = "PATRONYMIC", length = 15)
    private String patronymic;

    @Column(name = "LOGIN", nullable = false)
    @Lob
    @NotNull
    private String login;

    @Column(name = "PASSW", nullable = false)
    @Lob
    @NotNull
    private String passw;

    @Column(name = "RATING", nullable = false)
    @NotNull
    private Double rating;

    @InstanceName
    @Column(name = "NAME", nullable = false, length = 15)
    @NotNull
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getPassw() {
        return passw;
    }

    public void setPassw(String passw) {
        this.passw = passw;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}