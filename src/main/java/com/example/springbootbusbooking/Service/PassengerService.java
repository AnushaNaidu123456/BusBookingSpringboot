package com.example.springbootbusbooking.Service;

import com.example.springbootbusbooking.Entity.Passenger;
import com.example.springbootbusbooking.Repository.PassengerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassengerService {
    @Autowired
    PassengerRepo passengerRepo;
    public Passenger insert(Passenger passenger)
    {
        return passengerRepo.save(passenger);
    }
    public List<Passenger> insertmany(List<Passenger> passenger)
    {
        return passengerRepo.saveAll(passenger);
    }
    public List<Passenger> fetch()
    {
        return passengerRepo.findAll();
    }
    public Passenger fetchbyid(Integer id)
    {
        return passengerRepo.findById(id).orElse(null);
    }
    public Passenger update(Integer id,Passenger passenger)
    {
        Passenger passenger1=passengerRepo.findById(id).orElse(null);
        if(passenger1!=null)
        {
            passenger1.setPname(passenger.getPname());
            passenger1.setGender(passenger.getGender());
            passenger1.setAge(passenger.getAge());
            return passengerRepo.save(passenger);
        }
        return null;
    }
    public String delete(Integer id)
    {
        if(passengerRepo.existsById(id))
        {
            passengerRepo.deleteById(id);
            return "data deleted";
        }
        return "id doesnot existt";
    }
}
