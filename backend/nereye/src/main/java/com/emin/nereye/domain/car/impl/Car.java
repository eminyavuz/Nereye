package com.emin.nereye.domain.car.impl;

import com.emin.nereye.domain.advertisement.impl.Advertisement;
import com.emin.nereye.domain.brand.impl.Brand;
import com.emin.nereye.domain.color.impl.Color;
import com.emin.nereye.enumeration.FuelType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "car")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"brand", "color"})
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Enumerated(EnumType.STRING)
    @Column(name = "fuel_type")
    private FuelType fuel_type;
    @Column(name = "km")
    private Integer km;
    @Column(name = "gear_type")
    private boolean gear_type;
    @Column(name = "capacity")
    private Integer capacity;
    @Column(name = "model")
    private String model;
    @Column(name = "year")
    private Integer year;
    @Column(name = "img_url")
    private String img_url;
    @Column(name = "is_rented")
    private  boolean isRented;
    @ManyToOne(fetch = FetchType.EAGER, cascade =
            {
                    CascadeType.REFRESH,
                    CascadeType.MERGE,
                    CascadeType.REFRESH,
                    CascadeType.DETACH,

            })
    @JoinColumn(name = "brand_id")
    private Brand brand;
    @ManyToOne(fetch = FetchType.EAGER,
            cascade =
                    {
                            CascadeType.REFRESH,
                            CascadeType.MERGE,
                            CascadeType.REFRESH,
                            CascadeType.DETACH,
                    })
    @JoinColumn(name = "color_id")
    private Color color;
    @OneToOne(mappedBy = "car", cascade = CascadeType.ALL, orphanRemoval = true)
    private Advertisement advertisement;

}
