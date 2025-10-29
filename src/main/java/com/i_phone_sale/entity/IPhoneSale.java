package com.i_phone_sale.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@Entity
@Table(name = "iphone_sales")
public class IPhoneSale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false,length = 100)
    public String customerName;

    @Column(nullable = false,length = 50)
    public String phoneModel;

    @Column(nullable = false, length = 30)
    public String color;

    @Column(nullable = false)
    public Integer storageGb;

    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal price;

    @Column(nullable = false)
    public LocalDate saleDate;

    @Column(nullable = false, length = 100)
    public String storeLocation;

    @Column(nullable = false, updatable = false)
    public LocalDate createdAt = LocalDate.now();
}
