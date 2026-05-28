package com.example.passport.controller;

import com.example.passport.entity.Passport;
import com.example.passport.repository.PassportRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passports")
@CrossOrigin
public class PassportController {

    @Autowired
    private PassportRepository repository;

    @GetMapping
    public List<Passport> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Passport create(@RequestBody Passport passport) {
        return repository.save(passport);
    }

    @PutMapping("/{id}")
    public Passport update(@PathVariable Long id, @RequestBody Passport updated) {

        Passport p = repository.findById(id).orElseThrow();

        p.setStatus(updated.getStatus());

        return repository.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @GetMapping("/search/{name}")
    public List<Passport> search(@PathVariable String name) {
        return repository.findByApplicantName(name);
    }
}