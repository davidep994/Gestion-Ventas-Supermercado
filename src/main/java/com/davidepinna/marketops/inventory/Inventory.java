package com.davidepinna.marketops.inventory;
import com.davidepinna.marketops.catalog.*;import jakarta.persistence.*;
@Entity @Table(name="inventory",uniqueConstraints=@UniqueConstraint(columnNames={"branch_id","product_id"}))
public class Inventory{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="branch_id") private Branch branch;
@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="product_id") private Product product;
@Column(nullable=false) private int quantity;
@Column(name="reorder_level",nullable=false) private int reorderLevel;
protected Inventory(){} public Inventory(Branch b,Product p,int q,int r){branch=b;product=p;quantity=q;reorderLevel=r;}
public void setQuantity(int q){quantity=q;} public void decrease(int q){quantity-=q;}
public Long getId(){return id;} public Branch getBranch(){return branch;} public Product getProduct(){return product;} public int getQuantity(){return quantity;} public int getReorderLevel(){return reorderLevel;}
}
