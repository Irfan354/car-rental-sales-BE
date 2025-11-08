package com.arasmo.carrentalsales.carrentalsales_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arasmo.carrentalsales.carrentalsales_service.entity.Hoster;

public interface HosterRepository extends JpaRepository<Hoster, Long>{
    boolean existsByUserId(Long userId);
    // Optional<Hoster> findByUserId(Long userId);
    // Page<Hoster> findAll(Pageable pageable);

    Optional<Hoster> findByUserId(Long userId);
    
} 
