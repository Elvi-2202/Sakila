package com.hitema.sakila.mappers;

import com.hitema.sakila.dtos.CityDTO;
import com.hitema.sakila.entities.City;
import com.hitema.sakila.entities.Country;

public interface CityMapper {
    static CityDTO toDTO(City city) {
        return new CityDTO(city.getId(), city.getName(), city.getCountry().getId(), city.getCountry().getName(), city.getCapital());
    }

    static City toDAO(CityDTO dto){
        var country = new Country();
        country.setId(dto.countryId());
        return new City(dto.id(), dto.name(),country,null,dto.capital());
    }

}
