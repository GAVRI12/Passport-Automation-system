package com.example.passport.repository;

import com.example.passport.entity.Passport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PassportRepository extends JpaRepository<Passport, Long> {

    List<Passport> findByApplicantName(String applicantName);

}