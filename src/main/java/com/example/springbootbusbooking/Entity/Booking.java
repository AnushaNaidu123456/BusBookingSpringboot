package com.example.springbootbusbooking.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking{
    @Id
    private Integer Bookingid;
    private String source;
    private String destination;
    private Double price;
    private String date;
    @ManyToOne
    @JoinColumn(name="pid")
    Passenger passenger;
    @ManyToOne
    @JoinColumn(name="bid")
    Bus bus;

}
