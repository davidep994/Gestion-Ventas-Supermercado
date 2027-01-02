package com.davidepinna.marketops.catalog;
import com.davidepinna.marketops.common.ApiException;import jakarta.validation.*;import jakarta.validation.constraints.*;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;import java.util.List;
@RestController @RequestMapping("/api")
public class CatalogController{
private final BranchRepository branches;private final ProductRepository products;
public CatalogController(BranchRepository b,ProductRepository p){branches=b;products=p;}
public record BranchRequest(@NotBlank @Size(max=120) String name,@NotBlank @Size(max=80) String city){}
public record BranchResponse(Long id,String name,String city){static BranchResponse from(Branch b){return new BranchResponse(b.getId(),b.getName(),b.getCity());}}
public record ProductRequest(@NotBlank @Size(max=40) String sku,@NotBlank @Size(max=160) String name,@NotBlank @Size(max=80) String category,@NotNull @DecimalMin("0.00") BigDecimal price){}
public record ProductResponse(Long id,String sku,String name,String category,BigDecimal price){static ProductResponse from(Product p){return new ProductResponse(p.getId(),p.getSku(),p.getName(),p.getCategory(),p.getPrice());}}
@GetMapping("/branches") List<BranchResponse> branches(){return branches.findAll().stream().map(BranchResponse::from).toList();}
@PostMapping("/branches") ResponseEntity<BranchResponse> createBranch(@Valid @RequestBody BranchRequest r){return ResponseEntity.status(201).body(BranchResponse.from(branches.save(new Branch(r.name(),r.city()))));}
@GetMapping("/products") List<ProductResponse> products(){return products.findAll().stream().map(ProductResponse::from).toList();}
@PostMapping("/products") ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest r){
 if(products.existsBySkuIgnoreCase(r.sku())) throw ApiException.conflict("SKU_ALREADY_EXISTS","SKU already exists");
 return ResponseEntity.status(201).body(ProductResponse.from(products.save(new Product(r.sku().toUpperCase(),r.name(),r.category(),r.price()))));}
}
