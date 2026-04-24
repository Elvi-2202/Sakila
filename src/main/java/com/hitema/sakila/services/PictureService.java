package com.hitema.sakila.services;

import com.hitema.sakila.entities.Picture;
import com.hitema.sakila.repositories.CityRepository;
import com.hitema.sakila.repositories.CountryRepository;
import com.hitema.sakila.repositories.PictureRepository;
import org.springframework.stereotype.Service;

@Service
public class PictureService {
    private final PictureRepository repository;
    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;

    public PictureService(PictureRepository repository, CityRepository cityRepository, CountryRepository countryRepository) {
        this.repository = repository;
        this.cityRepository = cityRepository;
        this.countryRepository = countryRepository;
    }

    public byte[] getCityImage(Integer id) {
        if (!cityRepository.existsById(id)) {
            return null;
        }
        return repository.findByTypeAndEntityId("1", id)
                .map(Picture::getPicture)
                .orElse(null);
    }

    public byte[] getCountryImage(Integer id) {
        if (!countryRepository.existsById(id)) {
            return null;
        }
        return repository.findByTypeAndEntityId("1", id)
                .map(Picture::getPicture)
                .orElse(null);
    }
}