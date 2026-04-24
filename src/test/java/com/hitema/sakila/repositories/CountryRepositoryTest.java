package com.hitema.sakila.repositories;

import com.hitema.sakila.entities.City;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CountryRepositoryTest {

    private static final Logger log  = LoggerFactory.getLogger(CountryRepositoryTest.class);


    @Autowired
    private CountryRepository countryRepository;

    @BeforeEach
    void setUp() {
        assertNotNull(countryRepository,"ERROR : countryRepository not found...");
    }

    @Test
        @DisplayName("Find all countries")
            @Disabled
    void testFindAll(){
        var countries = countryRepository.findAll();
        log.info("------------------------------------------------------");
        countries.forEach(c->log.trace(c.toString()));
        log.info("--------------------Found {} countries--------------------",countries.size());
    }


    @Test
        @DisplayName("Find country by id")
            @Transactional
    void testFindById(){
        var countryId = 23;
        var country = countryRepository.findById(countryId).orElse(null);
        assertNotNull(country,"ERROR : Country not found, id "+" : "+countryId);
        log.info("Cities of country : {} ------------------",country.getName());
        var cities = country.getCities();
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------------Found {} cities--------------------",cities.size());
    }

}