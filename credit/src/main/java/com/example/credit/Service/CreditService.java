package com.example.credit.Service;

import com.example.credit.Model.Credit;
import com.example.credit.Repository.CreditRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditService {

    private final CreditRepository repository;

    public CreditService(CreditRepository repository) {
        this.repository = repository;
    }

    public void addCredit(Credit credit) {
        repository.save(credit);
    }

    public List<Credit> getCredits() {
        return repository.findAll();
    }

    public void updateCredit(Credit credit) {
        repository.update(credit);
    }

    public void deleteCredit(int id) {
        repository.delete(id);
    }
}
