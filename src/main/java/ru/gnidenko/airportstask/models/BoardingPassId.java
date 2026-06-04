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
public class BoardingPassId implements Serializable {

    @Column(name = "ticket_no", length = 13, columnDefinition = "char(13)")
    private String ticketNo;

    @Column(name = "flight_id")
    private Integer flightId;
}
