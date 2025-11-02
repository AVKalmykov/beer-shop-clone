package ru.alexandr.Beer_Shop.entity;
import jakarta.persistence.*;
import ru.alexandr.Beer_Shop.entity.enums.SnackType;
import ru.alexandr.Beer_Shop.entity.enums.SnackVolume;


import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "snack")
public class Snack {
    @Id
    String id;
    @Column(name = "name", nullable = false)
    String snackName;
    @Column(name = "price", nullable = false)
    BigDecimal price;
    @Column(name = "date_of_manufacture", nullable = false)
    LocalDate dateOfManufacture;
    @Column(name = "best_before_date", nullable = false)
    LocalDate bestBeforeDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "snack_type", nullable = false)
    SnackType type;
    @Enumerated(EnumType.STRING)
    @Column(name = "snack_volume", nullable = false)
    SnackVolume volume;

}
