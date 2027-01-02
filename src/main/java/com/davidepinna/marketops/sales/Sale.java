package com.davidepinna.marketops.sales;
import com.davidepinna.marketops.catalog.*;import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="sales") public class Sale{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="branch_id") private Branch branch;
@Column(nullable=false,precision=12,scale=2) private BigDecimal total=BigDecimal.ZERO;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
@OneToMany(mappedBy="sale",cascade=CascadeType.ALL,orphanRemoval=true) private List<SaleItem> items=new ArrayList<>();
protected Sale(){} public Sale(Branch b){branch=b;}
public void addItem(SaleItem i){i.setSale(this);items.add(i);total=total.add(i.getLineTotal());}
public Long getId(){return id;} public Branch getBranch(){return branch;} public BigDecimal getTotal(){return total;} public Instant getCreatedAt(){return createdAt;} public List<SaleItem> getItems(){return items;}
}
