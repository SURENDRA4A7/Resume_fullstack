package com.example.credit.Controller;

import com.example.credit.Model.Credit;
import com.example.credit.Service.CreditService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
@CrossOrigin(origins = "http://localhost:3000")
public class CreditController {

    private final CreditService service;

    public CreditController(CreditService service) {
        this.service = service;
    }

    @PostMapping
    public void addCredit(@RequestBody Credit credit) {
        service.addCredit(credit);
    }

    @GetMapping
    public List<Credit> getAllCredits() {
        return service.getCredits();
    }

    @PutMapping
    public void updateCredit(@RequestBody Credit credit) {
        service.updateCredit(credit);
    }

    @DeleteMapping("/{id}")
    public void deleteCredit(@PathVariable int id) {
        service.deleteCredit(id);
    }
}
