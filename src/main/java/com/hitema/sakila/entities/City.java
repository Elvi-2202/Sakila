package com.hitema.sakila.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
    @Table(name = "city")
public class City {
    @Id
        @Column(name = "city_id")
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "city")
    private String name;

//    @Column(name = "country_id")
//    private Integer countryId;

    @ManyToOne(fetch = FetchType.EAGER)
        @JoinColumn(name = "country_id", referencedColumnName = "country_id")
    @JsonIgnoreProperties("cities")
    private Country country;

    @Column(name = "last_update")
    private LocalDateTime lastUpdate;

    private Boolean capital;

    public City() {}

    public City(Integer id, String name, Country country, LocalDateTime lastUpdate, Boolean capital) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.lastUpdate = lastUpdate;
        this.capital = capital;
    }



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

    public Boolean getCapital() {
        return capital;
    }

    public void setCapital(Boolean capital) {
        this.capital = capital;
    }

    public Country getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "City{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", country=" + country +
                ", lastUpdate=" + lastUpdate +
                ", capital=" + capital +
                '}';
    }
}
