package com.example.springbootbusbooking.Controller;

import com.example.springbootbusbooking.Entity.Booking;
import com.example.springbootbusbooking.Entity.Bus;
import com.example.springbootbusbooking.Repository.BookingRepo;
import com.example.springbootbusbooking.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired
    BookingService bookingService;
    @PostMapping("/insert")
    public Booking insert(@RequestBody Booking booking)
    {
        return bookingService.insert(booking);
    }
    @PostMapping("/insertmany")
    public List<Booking> insertmany(@RequestBody List<Booking> booking)
    {
        return bookingService.insertmany(booking);
    }
    @GetMapping("/fetch")
    public List<Booking> fetch()
    {
        return bookingService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Booking fetchbyid(@PathVariable Integer id)
    {
        return bookingService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Booking update(@PathVariable Integer id,@RequestBody Booking booking)
    {
        return bookingService.update(id,booking);
    }
    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return bookingService.delete(id);
    }
}
