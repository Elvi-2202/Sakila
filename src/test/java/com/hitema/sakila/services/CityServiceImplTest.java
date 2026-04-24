package com.hitema.sakila.services;

import com.hitema.sakila.dtos.CityDTO;
import com.hitema.sakila.mappers.CityMapper;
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
class CityServiceImplTest {

    private static final Logger log  = LoggerFactory.getLogger(CityServiceImplTest.class);

    @Autowired
    ICity cityService;

    @BeforeEach
    void setUp() {
        log.info("Check for cityService injection ") ;
        assertNotNull(cityService,"ERROR : cityService not found...");
    }

    @Test
        @DisplayName("Create a city")
    void create() {
        var name="Pouldard";
        var countryId =  102;
        log.info("Create a city : {} , countryId : {}",name,countryId);
        CityDTO dto = new CityDTO(null,name,countryId, null, false);
        var city = cityService.create(CityMapper.toDAO(dto));
        log.info("City created : {}",city);
    }

    @Test
        @DisplayName("Find a city by id")
    void read() {
        var cityId = 401;
        log.info("Find a city by id : {}",cityId);
        assertNotNull(cityService,"ERROR : cityService not found...");
        var city = cityService.read(cityId);
        log.info("City founded : {}",city.toString());
    }

    @Test
    void update() {
    }

    @Test
        @DisplayName("Delete a city by id")
            @Disabled
    void delete() {
        var cityId = 635;
        log.info("Delete a city by id : {}",cityId);
        assertTrue(cityService.delete(cityId),"ERROR : city not deleted...");
        log.info("Delete a city AGAIN by id : {}",cityId);
        assertTrue(cityService.delete(cityId),"ERROR : city does not exists...");
    }

    @Test
        @DisplayName("Find all cities")
    void readAll() {
        log.info("Find all cities");
        var cities = cityService.readAll();
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",cities.size());
    }

    @Test
        @DisplayName("Find all cities capital")
    void allCapitals() {
        log.info("Find all cities capital");
        var cities = cityService.allCapitals();
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",cities.size());
    }

    @Test
        @DisplayName("Search city by name")
    void getByNameLike() {
        var name = "Poul" ;
        log.info("Search city name like {} ",name);
        var cities = cityService.nameLike(name);
        cities.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",cities.size());
    }
}