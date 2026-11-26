package com.example.springbootbusbooking.Repository;

import com.example.springbootbusbooking.Entity.Bus;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepo extends JpaRepository<Bus,Integer> {
}
