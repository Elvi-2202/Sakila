package com.hitema.sakila.controllers;

import com.hitema.sakila.dtos.CityDTO;
import com.hitema.sakila.mappers.CityMapper;
import com.hitema.sakila.services.ICity;
import jakarta.websocket.server.PathParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/city")
public class CityController {
    private static final Logger log  = LoggerFactory.getLogger(CityController.class);
    private  final ICity cityService;

    public CityController(ICity cityService) {
        this.cityService = cityService;
    }

    @GetMapping({"", "/all"})
    public List<CityDTO> allCities() {
        return cityService.readAll().stream().map(c -> CityMapper.toDTO(c)).toList();
    }
    @GetMapping("/capitals")
    public List<CityDTO> allCapitals() {
        return cityService.allCapitals().stream().map(c -> CityMapper.toDTO(c)).toList();
    }

    @GetMapping("/namelike/{str}")
    public List<CityDTO> nameLike(@PathVariable String str) {
        return cityService.nameLike(str).stream().map(c -> CityMapper.toDTO(c)).toList();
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
