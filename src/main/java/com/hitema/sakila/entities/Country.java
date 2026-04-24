package com.hitema.sakila.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
    @Table(name = "country")
public class Country {
    public Country() {
    }

    public Country(Integer id, String name, LocalDateTime lastUpdate, List<City> cities) {
        this.id = id;
        this.name = name;
        this.lastUpdate = lastUpdate;
        this.cities = cities;
    }

    @Id
        @Column(name = "country_id")
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "country")
    private String name;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate ;

    @OneToMany(mappedBy="country",fetch = FetchType.LAZY)
    @JsonIgnore
    private List<City> cities;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public List<City> getCities() {
        return cities;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    @Override
    public String toString() {
        return "Country{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastUpdate=" + lastUpdate +
                ", cities=[...] " +
                '}';
    }
}
