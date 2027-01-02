package com.davidepinna.marketops.catalog;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="products") public class Product{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,unique=true,length=40) private String sku;
@Column(nullable=false,length=160) private String name;
@Column(nullable=false,length=80) private String category;
@Column(nullable=false,precision=12,scale=2) private BigDecimal price;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected Product(){} public Product(String s,String n,String c,BigDecimal p){sku=s;name=n;category=c;price=p;}
public Long getId(){return id;} public String getSku(){return sku;} public String getName(){return name;} public String getCategory(){return category;} public BigDecimal getPrice(){return price;}
}
