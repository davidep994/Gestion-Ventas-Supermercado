package com.davidepinna.marketops.sales;
import com.davidepinna.marketops.catalog.Product;import jakarta.persistence.*;import java.math.*;
@Entity @Table(name="sale_items") public class SaleItem{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="sale_id") private Sale sale;
@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id") private Product product;
@Column(nullable=false) private int quantity;
@Column(name="unit_price",nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
@Column(name="line_total",nullable=false,precision=12,scale=2) private BigDecimal lineTotal;
protected SaleItem(){} public SaleItem(Product p,int q){product=p;quantity=q;unitPrice=p.getPrice();lineTotal=unitPrice.multiply(BigDecimal.valueOf(q)).setScale(2,RoundingMode.HALF_UP);}
void setSale(Sale s){sale=s;}
public Long getId(){return id;} public Product getProduct(){return product;} public int getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;} public BigDecimal getLineTotal(){return lineTotal;}
}
