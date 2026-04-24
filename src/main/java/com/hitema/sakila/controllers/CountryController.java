package com.hitema.sakila.controllers;

import com.hitema.sakila.dtos.CountryDTO;
import com.hitema.sakila.mappers.CountryMapper;
import com.hitema.sakila.services.ICountry;
import com.hitema.sakila.services.PictureService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {

    private final ICountry countryService;
    private final PictureService pictureService;

    public CountryController(ICountry countryService, PictureService pictureService) {
        this.countryService = countryService;
        this.pictureService = pictureService;
    }

    @GetMapping(value = "/{id}/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getCountryImage(@PathVariable Integer id) {
        byte[] image = pictureService.getCountryImage(id);
        if (image == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(image);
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
        return CountryMapper.toDTO(dao);
    }
}