package com.example.springbootbusbooking.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Passenger {
    @Id
    private Integer pid;
    private String pname;
    private Long pphone;
    private String gender;
    private Integer age;

}
