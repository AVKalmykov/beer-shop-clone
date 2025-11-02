package ru.alexandr.Beer_Shop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="shop")
public class Shop {
    @Id
    String id;
    @Column(name = "name", nullable = false)
    String name;
    @Column(name = "address", nullable = false)
    String address;
    @Column(name = "phone", nullable = false)
    String phone;
    @Column(name = "email", nullable = false)
    String email;

}
