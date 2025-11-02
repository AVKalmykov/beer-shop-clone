package ru.alexandr.Beer_Shop.entity;
import jakarta.persistence.*;
import ru.alexandr.Beer_Shop.entity.enums.BeerType;
import ru.alexandr.Beer_Shop.entity.enums.BeerVolume;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "beer")
public class Beer {
    @Id
    String id;
    @Column(name = "name", nullable = false)
    String beerName;
    @Column(name = "price", nullable = false)
    BigDecimal price;
    @Column(name = "date_of_manufacture", nullable = false)
    LocalDate dateOfManufacture;
    @Column(name = "best_before_date", nullable = false)
    LocalDate bestBeforeDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "beer_volume", nullable = false)
    BeerVolume volume;
    @Enumerated(EnumType.STRING)
    @Column(name = "beer_type", nullable = false)
    BeerType type;


}
