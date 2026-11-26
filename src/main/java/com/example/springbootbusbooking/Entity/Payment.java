package com.example.springbootbusbooking.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    @Id
    private Integer Paymentid;
    private String paymentmode;
    private String paymentstatus;
    @OneToOne
    @JoinColumn(name="Bookingid")
    Booking booking;
}
