package com.akshaya.repository;

import com.akshaya.entity.Application;
import com.akshaya.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    
    List<Application> findByUserOrderByCreatedAtDesc(User user);
    
    Optional<Application> findByApplicationId(String applicationId);
    
    List<Application> findByUserAndStatus(User user, Application.ApplicationStatus status);
}




