package ru.gnidenko.airportstask.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "aircrafts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Aircraft {

    @Id
    @Column(name = "aircraft_code", length = 3, columnDefinition = "char(3)")
    private String aircraftCode;

    @Column(name = "model", nullable = false, columnDefinition = "text")
    private String model;

    @Column(name = "range", nullable = false)
    private Integer range;
}
