package com.example.springbootbusbooking.Service;

import com.example.springbootbusbooking.Entity.Booking;
import com.example.springbootbusbooking.Entity.Bus;
import com.example.springbootbusbooking.Repository.BookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    BookingRepo bookingRepo;
    public Booking insert(Booking booking)
    {
        return bookingRepo.save(booking);
    }
    public List<Booking> insertmany(List<Booking> booking)
    {
        return bookingRepo.saveAll(booking);
    }
    public List<Booking> fetch()
    {
        return bookingRepo.findAll();
    }
    public Booking fetchbyid(Integer id)
    {
        return bookingRepo.findById(id).orElse(null);
    }
    public Booking update(Integer id,Booking booking)
    {
        Booking booking1=bookingRepo.findById(id).orElse(null);
        if(booking1!=null)
        {
            booking1.setSource(booking.getSource());
            booking1.setDestination(booking.getDestination());
            booking1.setDate(booking.getDate());
            booking1.setPrice(booking.getPrice());
            return bookingRepo.save(booking);
        }
        return null;
    }
    public String delete(Integer id)
    {
        if(bookingRepo.existsById(id))
        {
            bookingRepo.deleteById(id);
            return "data deleted";
        }
        return "id doesnot existt";
    }
}
