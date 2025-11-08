package com.arasmo.carrentalsales.carrentalsales_service.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arasmo.carrentalsales.carrentalsales_service.entity.City;

public interface CityRepository extends JpaRepository<City,Long>{

    List<City> findByStateId(Long stateId);
}
