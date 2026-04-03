package com.anshi.ecom.model;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

// import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String descr;
    private String brand;   
    private double price;
    private String category;
    private Date releaseDate;
    private boolean available;
    private int stockQuantity;
    private  String imageName;
    private  String imageType;
    @Lob
    @JsonIgnore
    private byte[] imageData;


}
