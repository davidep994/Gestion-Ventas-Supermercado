package com.davidepinna.marketops.catalog;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="branches") public class Branch{
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@Column(nullable=false,length=120) private String name;
@Column(nullable=false,length=80) private String city;
@Column(name="created_at",nullable=false) private Instant createdAt=Instant.now();
protected Branch(){} public Branch(String n,String c){name=n;city=c;}
public Long getId(){return id;} public String getName(){return name;} public String getCity(){return city;}
}
