package com.davidepinna.marketops.config;
import com.davidepinna.marketops.auth.*;import com.davidepinna.marketops.catalog.*;import com.davidepinna.marketops.inventory.*;import com.davidepinna.marketops.sales.*;
import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;import java.util.List;
@Configuration public class DemoDataInitializer{
@Bean @Transactional CommandLineRunner demo(AppUserRepository users,BranchRepository branches,ProductRepository products,InventoryRepository inventory,SaleService saleService,PasswordEncoder encoder){
 return args->{
  if(!users.existsByEmailIgnoreCase("admin@marketops.example")) users.save(new AppUser("admin@marketops.example",encoder.encode("demo1234"),"ADMIN"));
  if(branches.count()>0) return;
  var hoengg=branches.save(new Branch("MarketOps Höngg","Zürich"));
  var wiedikon=branches.save(new Branch("MarketOps Wiedikon","Zürich"));
  var coffee=products.save(new Product("CAF-001","Espresso Beans 1kg","Coffee",new BigDecimal("18.90")));
  var milk=products.save(new Product("DAI-001","Organic Milk 1L","Dairy",new BigDecimal("1.95")));
  var bread=products.save(new Product("BAK-001","Sourdough Loaf","Bakery",new BigDecimal("5.50")));
  var choc=products.save(new Product("SWE-001","Swiss Chocolate 100g","Sweets",new BigDecimal("3.20")));
  inventory.saveAll(List.of(new Inventory(hoengg,coffee,42,10),new Inventory(hoengg,milk,8,12),new Inventory(hoengg,bread,25,8),new Inventory(hoengg,choc,60,15),
   new Inventory(wiedikon,coffee,30,10),new Inventory(wiedikon,milk,50,12),new Inventory(wiedikon,bread,18,8),new Inventory(wiedikon,choc,44,15)));
  saleService.create(hoengg.getId(),List.of(new SaleService.Line(coffee.getId(),2),new SaleService.Line(choc.getId(),3)));
  saleService.create(wiedikon.getId(),List.of(new SaleService.Line(milk.getId(),4),new SaleService.Line(bread.getId(),2)));
 };}
}
