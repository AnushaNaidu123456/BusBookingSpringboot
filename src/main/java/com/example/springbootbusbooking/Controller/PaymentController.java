package com.example.springbootbusbooking.Controller;

import com.example.springbootbusbooking.Entity.Payment;
import com.example.springbootbusbooking.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    PaymentService paymentService;
    @PostMapping("/insert")
    public Payment insert(@RequestBody Payment payment)
    {
        return paymentService.insert(payment);
    }
    @PostMapping("/insertmany")
    public List<Payment> insertmany(@RequestBody List<Payment> payment)
    {
        return paymentService.insertmany(payment);
    }
    @GetMapping("/fetch")
    public List<Payment> fetch()
    {
        return paymentService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Payment fetchbyid(@PathVariable Integer id)
    {
        return paymentService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Payment update(@PathVariable Integer id,@RequestBody Payment payment)
    {
        return paymentService.update(id,payment);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return paymentService.delete(id);
    }
}
