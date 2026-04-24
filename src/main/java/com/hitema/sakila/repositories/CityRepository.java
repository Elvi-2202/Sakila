package com.hitema.sakila.repositories;

import com.hitema.sakila.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {

    List<City> findByNameContains(String name);
    List<City> findByCountryId(Integer countryId);
    List<City> findByCapitalIsTrue();
}
