package com.hitema.sakila.dtos;

public record CityDTO(Integer id, String name, Integer countryId, String countryName, Boolean capital) {
}
