package com.example.demo.Service;

import com.example.demo.Model.Bill;
import com.example.demo.Model.Doctor;
import com.example.demo.Repository.BillRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepo billRepo;

    public List<Bill> getAllBills(Bill bill) {
                return  billRepo.findAll();
    }

    public Bill getBillById(long id) {
        return billRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));
    }

    public Bill createBill(Bill bill) {
       return  billRepo.save(bill);
    }

    public void deleteBillById(long id) {
        billRepo.deleteById(id);
    }

    public Bill updateBillById(long id, Bill bill) {
        Bill  exitBill = billRepo.findById(id).orElseThrow(()->new RuntimeException("Bill not found"+id));
        exitBill.setPatientName(bill.getPatientName());
        exitBill.setAmount(bill.getAmount());

        return billRepo.save(exitBill);
    }
}
