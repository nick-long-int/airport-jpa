package ru.gnidenko.airportstask.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class SeatId implements Serializable {

    @Column(name = "aircraft_code", length = 3, columnDefinition = "char(3)")
    private String aircraftCode;

    @Column(name = "seat_no", length = 4)
    private String seatNo;
}
