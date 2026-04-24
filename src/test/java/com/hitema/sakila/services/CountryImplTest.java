package com.hitema.sakila.services;

import com.hitema.sakila.dtos.CountryDTO;
import com.hitema.sakila.mappers.CountryMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CountryImplTest {
    private static final Logger log  = LoggerFactory.getLogger(CountryImplTest.class);

    @Autowired
    ICountry countryService;

    @BeforeEach
    void setUp() {
        log.info("Check for countryService injection ") ;
        assertNotNull(countryService,"ERROR : countryService not found...");
    }

    @Test
        @DisplayName("Read country by id")
    void read() {
        log.info("Read country by id");
        var countryId = 23;
        var country = countryService.read(countryId);
        assertNotNull(country,"ERROR : Country not found, id "+" : "+countryId);
        log.info(country.toString());
    }

    @Test
        @DisplayName("Find all countries")
    void findAll() {
        log.info("Find all countries");
        var countries = countryService.readAll();
        countries.forEach(c->log.trace(c.toString()));
        log.info("--------------- Cities founded : {} ------------",countries.size());
    }

    @Test
        @DisplayName("Create country")
    void create() {
        var name="Hitema";
        log.info("Create country : {} ",name);
        var dto = new CountryDTO(null,name ) ;
        var country = countryService.create(CountryMapper.toDAO(dto));
        assertNotNull(country,"ERROR : Country not created");
        log.info(country.toString());

    }
}