package com.example.springbootbusbooking.Service;

import com.example.springbootbusbooking.Entity.Payment;
import com.example.springbootbusbooking.Repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    @Autowired
    PaymentRepo paymentRepo;
    public Payment insert(Payment payment)
    {
        return paymentRepo.save(payment);
    }
    public List<Payment> insertmany(List<Payment> payment)
    {
        return paymentRepo.saveAll(payment);
    }
    public List<Payment> fetch()
    {
        return paymentRepo.findAll();
    }
    public Payment fetchbyid(Integer id)
    {
        return paymentRepo.findById(id).orElse(null);
    }
    public Payment update(Integer id,Payment payment)
    {
        Payment payment1=paymentRepo.findById(id).orElse(null);
        if(payment1!=null)
        {
            payment1.setPaymentmode(payment.getPaymentmode());
            payment1.setPaymentstatus(payment.getPaymentstatus());
            return paymentRepo.save(payment);
        }
        return null;
    }
    public String delete(Integer id)
    {
        if(paymentRepo.existsById(id))
        {
            paymentRepo.deleteById(id);
            return "data deleted";
        }
        return "id not found";
    }
}
