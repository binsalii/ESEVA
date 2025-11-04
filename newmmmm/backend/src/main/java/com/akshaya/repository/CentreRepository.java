package com.akshaya.repository;

import com.akshaya.entity.Centre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CentreRepository extends JpaRepository<Centre, Long> {
    
    List<Centre> findByIsActiveTrue();
    
    List<Centre> findByDistrictAndIsActiveTrue(String district);
}




