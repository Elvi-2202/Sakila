package com.hitema.sakila.services;

import com.hitema.sakila.entities.Country;
import com.hitema.sakila.repositories.CountryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CountryServiceImpl implements ICountry{

    private static final Logger log  = LoggerFactory.getLogger(CountryServiceImpl.class);

    private final CountryRepository countryRepository;

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public Country create(Country country) {
        return countryRepository.save(country);
    }

    @Override
    public Country read(Integer id) {
        return countryRepository.findById(id).orElse(null);
    }

    @Override
    public Country update(Country country) {
        log.error("Country update not yet implemented");
        return null;
    }

    @Override
    public void delete(Integer countryId) {
        log.error("delete update not yet implemented");
    }

    @Override
    public List<Country> readAll() {
        return countryRepository.findAll();
    }
}
