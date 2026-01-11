package com.jco.bankbackend.repository;

import com.jco.bankbackend.entity.OTPCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OTPCodeRepository extends JpaRepository<OTPCode, Long> {

}
