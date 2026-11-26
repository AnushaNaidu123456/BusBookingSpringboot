package com.example.springbootbusbooking.Repository;

import com.example.springbootbusbooking.Entity.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PassengerRepo extends JpaRepository<Passenger,Integer> {

}
