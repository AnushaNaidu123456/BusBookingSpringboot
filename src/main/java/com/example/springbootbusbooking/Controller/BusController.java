package com.example.springbootbusbooking.Controller;

import com.example.springbootbusbooking.Entity.Bus;
import com.example.springbootbusbooking.Entity.Passenger;
import com.example.springbootbusbooking.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusController {
    @Autowired
    BusService busService;
    @PostMapping("/insert")
    public Bus insert(@RequestBody Bus bus)
    {
        return busService.insert(bus);
    }
    @PostMapping("/insertmany")
    public List<Bus> insertmany(@RequestBody List<Bus> bus)
    {
        return busService.insertmany(bus);
    }
    @GetMapping("/fetch")
    public List<Bus> fetch()
    {
        return busService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Bus fetchbyid(@PathVariable Integer id)
    {
        return busService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Bus update(@PathVariable Integer id,@RequestBody Bus bus)
    {
        return busService.update(id,bus);
    }
    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return busService.delete(id);
    }
}
