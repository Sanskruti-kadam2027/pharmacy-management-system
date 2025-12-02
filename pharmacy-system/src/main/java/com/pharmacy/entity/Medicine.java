package com.pharmacy.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;   // IMPORTANT: Integer used instead of Long

    private String name;
    private String company;
    private String category;
    private int quantity;
    private double price;
}
