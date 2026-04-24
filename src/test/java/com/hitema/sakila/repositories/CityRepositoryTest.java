package com.hitema.sakila.repositories;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CityRepositoryTest {

    private static final Logger log  = LoggerFactory.getLogger(CityRepositoryTest.class);

    @Autowired
    CityRepository cityRepository;

    @BeforeEach
    void setUp() {
        log.info("Check for cityRepository") ;
        assertNotNull(cityRepository,"ERROR : cityRepository not found...");
    }

    @Test
        @DisplayName("Find all cities")
            @Disabled
    void testFindAll(){
        var cities = cityRepository.findAll();
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",cities.size());
    }


    @Test
        @DisplayName("Find all cities contain string")
    void findByNameContains() {
        String str = "Pa" ;
        log.info("Find all cities contain string : {}",str);
        var cities = cityRepository.findByNameContains(str);
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",cities.size());
    }

    @Test
        @DisplayName("Find all cities by country id")
    void findByCountryId() {
        var countryId = 23;
        var result = 53;
        var cities = cityRepository.findByCountryId(countryId);
        assertEquals(result,cities.size(),"ERROR : Wrong number of cities found");
        log.info("Find all cities by country Id : {}",countryId);
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------------Found {} cities--------------------",cities.size());
    }

    @Test
        @DisplayName("Find all cities capital")
    void findAllCapitals(){
        log.info("Find all cities capital");
        var cities = cityRepository.findByCapitalIsTrue();
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------------Found {} cities--------------------",cities.size());
    }
}