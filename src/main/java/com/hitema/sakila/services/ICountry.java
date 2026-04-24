package com.hitema.sakila.services;

import com.hitema.sakila.entities.Country;

import java.util.List;

/**
 *  Interface for Country Service CRUD
 */
public interface ICountry {
    Country create(Country country);
    Country read(Integer id);
    Country update(Country country);
    void delete(Integer id);
    List<Country> readAll();
}
