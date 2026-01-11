package com.jco.bankbackend.repository;

import com.jco.bankbackend.entity.Releve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReleveRepository extends JpaRepository<Releve, Long> {

}
