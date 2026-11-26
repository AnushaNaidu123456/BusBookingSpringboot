package com.example.springbootbusbooking.Service;

import com.example.springbootbusbooking.Entity.Bus;
import com.example.springbootbusbooking.Entity.Passenger;
import com.example.springbootbusbooking.Repository.BusRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {
    @Autowired
    BusRepo busRepo;
    public Bus insert(Bus bus)
    {
        return busRepo.save(bus);
    }
    public List<Bus> insertmany(List<Bus> bus)
    {
        return busRepo.saveAll(bus);
    }
    public List<Bus> fetch()
    {
        return busRepo.findAll();
    }
    public Bus fetchbyid(Integer id)
    {
        return busRepo.findById(id).orElse(null);
    }
    public Bus update(Integer id,Bus bus)
    {
        Bus bus1=busRepo.findById(id).orElse(null);
        if(bus1!=null)
        {
           bus1.setBusname(bus.getBusname());
            bus1.setBustype(bus.getBustype());
           bus1.setSeattype(bus.getSeattype());
            return busRepo.save(bus);
        }
        return null;
    }
    public String delete(Integer id)
    {
        if(busRepo.existsById(id))
        {
            busRepo.deleteById(id);
            return "data deleted";
        }
        return "id doesnot existt";
    }
}
