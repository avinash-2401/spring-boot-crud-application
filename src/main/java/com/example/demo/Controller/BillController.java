package com.example.demo.Controller;

import com.example.demo.Model.Bill;
import com.example.demo.Service.BillService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping ("/api/v1/bill")
@RequiredArgsConstructor
public class BillController {


    private final BillService billService;

    @GetMapping
    public List<Bill>getAllBills() {
        return billService.getAllBills(null);
    }

       @GetMapping("/{id}")
        public Bill getBilltById(@PathVariable long id) {
        return billService.getBillById(id);
    }
        @PostMapping
        public Bill billCreated(@RequestBody Bill bill){
        return billService.createBill(bill);
    }

    @DeleteMapping("/{id}")
    public void deletBillById(@PathVariable long id) {
        billService.deleteBillById(id);
    }

    @PutMapping("/{id}")
    public Bill updateBillById(@PathVariable long id , @RequestBody Bill bill) {
        return billService.updateBillById(id ,  bill);
    }
}
