package com.hitema.sakila.services;

import com.hitema.sakila.entities.City;
import com.hitema.sakila.repositories.CityRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CityServiceImpl implements ICity{
    private static final Logger log  = LoggerFactory.getLogger(CityServiceImpl.class);
    private final CityRepository cityRepository;

    public CityServiceImpl(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Override
    public City create(City city) {
        if ( city.getLastUpdate() == null)
            city.setLastUpdate(LocalDateTime.now());
        return cityRepository.save(city);
    }

    @Override
    public City read(Integer id) {
        return cityRepository.findById(id).orElse(null);
    }

    @Override
    public City update(City city) {
        city.setLastUpdate(LocalDateTime.now());
        return cityRepository.save(city);
    }

    @Override
    public Boolean delete(Integer id) {
        cityRepository.deleteById(id);
        var city = read(id);
        if(city != null)
            log.error("City not deleted");
        return (city == null);
    }

    @Override
    public List<City> readAll() {
        return cityRepository.findAll();
    }

    @Override
    public List<City> allCapitals() {
        return cityRepository.findByCapitalIsTrue();
    }

    @Override
    public List<City> nameLike(String name) {
        return cityRepository.findByNameContains(name);
    }
}
