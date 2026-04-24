package com.hitema.sakila.mappers;

import com.hitema.sakila.dtos.CountryDTO;
import com.hitema.sakila.entities.Country;

import java.time.LocalDateTime;

/**
 * Country Mapper - Pattern DTO pour la saisie
 */
public interface CountryMapper {
    static CountryDTO toDTO(Country country) {
        return new CountryDTO(country.getId(), country.getName());
    }
    static Country toDAO(CountryDTO dto) {
        return new Country(dto.id(),dto.name(), LocalDateTime.now(),null);
    }
}
