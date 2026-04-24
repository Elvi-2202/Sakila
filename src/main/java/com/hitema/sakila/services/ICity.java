package com.hitema.sakila.services;

import com.hitema.sakila.entities.City;

import java.util.List;

public interface ICity {
    City create(City country);
    City read(Integer id);
    City update(City country);
    Boolean delete(Integer id);
    List<City> readAll();
    List<City> allCapitals();
    List<City> nameLike(String name);
}
