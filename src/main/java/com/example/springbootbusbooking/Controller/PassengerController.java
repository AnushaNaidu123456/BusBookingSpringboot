package com.example.springbootbusbooking.Controller;

import com.example.springbootbusbooking.Entity.Passenger;
import com.example.springbootbusbooking.Service.PassengerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
    @Autowired
    PassengerService passengerService;
    @PostMapping("/insert")
    public Passenger insert(@RequestBody Passenger passenger)
    {
        return passengerService.insert(passenger);
    }
    @PostMapping("/insertmany")
    public List<Passenger> insertmany(@RequestBody List<Passenger> passenger)
    {
        return passengerService.insertmany(passenger);
    }
    @GetMapping("/fetch")
    public List<Passenger> fetch()
    {
        return passengerService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Passenger fetchbyid(@PathVariable Integer id)
    {
        return passengerService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Passenger update(@PathVariable Integer id,@RequestBody Passenger passenger)
    {
        return passengerService.update(id,passenger);
    }
    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return passengerService.delete(id);
    }
}
