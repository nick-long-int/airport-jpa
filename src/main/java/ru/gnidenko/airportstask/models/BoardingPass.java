package ru.gnidenko.airportstask.models;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "boarding_passes")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BoardingPass {

    @EmbeddedId
    private BoardingPassId id;

    @MapsId
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(name = "ticket_no", referencedColumnName = "ticket_no"),
        @JoinColumn(name = "flight_id", referencedColumnName = "flight_id")
    })
    private TicketFlight ticketFlight;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;
}
