package com.hitema.sakila.controllers;


import com.hitema.sakila.dtos.CountryDTO;
import com.hitema.sakila.mappers.CountryMapper;
import com.hitema.sakila.services.ICountry;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/country")
public class CountryController {

    private final ICountry countryService;

    public CountryController(ICountry countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/all")
    public List<CountryDTO> allCountries() {
        return countryService.readAll()
                .stream()
                .map(CountryMapper::toDTO).toList();
    }

    @PostMapping("/create")
    public CountryDTO create(@RequestBody CountryDTO dto) {
        var dao = countryService.create(CountryMapper.toDAO(dto));
        return CountryMapper.toDTO(dao) ;
    }
}
