package com.hitema.sakila.controllers;

import com.hitema.sakila.dtos.CityDTO;
import com.hitema.sakila.mappers.CityMapper;
import com.hitema.sakila.services.ICity;
import com.hitema.sakila.services.PictureService; // Import manquant
import org.springframework.http.MediaType;      // Import manquant
import org.springframework.http.ResponseEntity; // Import manquant
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/city")
public class CityController {

    private final ICity cityService;
    private final PictureService pictureService;

    public CityController(ICity cityService, PictureService pictureService) {
        this.cityService = cityService;
        this.pictureService = pictureService;
    }

    @GetMapping(value = "/{id}/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<byte[]> getCityImage(@PathVariable Integer id) {
        byte[] image = pictureService.getCityImage(id); // Appel à la méthode sécurisée
        if (image == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(image);
    }

    @GetMapping({"", "/all"})
    public List<CityDTO> allCities() {
        return cityService.readAll().stream()
                .map(CityMapper::toDTO)
                .toList();
    }

    @GetMapping("/capitals")
    public List<CityDTO> allCapitals() {
        return cityService.allCapitals().stream()
                .map(CityMapper::toDTO)
                .toList();
    }

    @GetMapping("/namelike/{str}")
    public List<CityDTO> nameLike(@PathVariable String str) {
        return cityService.nameLike(str).stream()
                .map(CityMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public CityDTO read(@PathVariable Integer id) {
        return CityMapper.toDTO(cityService.read(id));
    }

    @GetMapping("/{id}/delete")
    public Boolean delete(@PathVariable Integer id) {
        return cityService.delete(id);
    }

    @PostMapping("/create")
    public CityDTO create(@RequestBody CityDTO dto) {
        return CityMapper.toDTO(cityService.create(CityMapper.toDAO(dto)));
    }

    @PostMapping("/update")
    public CityDTO update(@RequestBody CityDTO dto) {
        return CityMapper.toDTO(cityService.update(CityMapper.toDAO(dto)));
    }
}