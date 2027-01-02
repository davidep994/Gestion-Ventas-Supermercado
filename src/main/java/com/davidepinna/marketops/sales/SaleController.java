package com.davidepinna.marketops.sales;
import jakarta.validation.*;import jakarta.validation.constraints.*;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;import java.time.Instant;import java.util.List;
@RestController @RequestMapping("/api/sales")
public class SaleController{
private final SaleService service;private final SaleRepository sales;
public SaleController(SaleService s,SaleRepository r){service=s;sales=r;}
public record LineRequest(@NotNull Long productId,@Min(1) int quantity){}
public record SaleRequest(@NotNull Long branchId,@NotEmpty List<@Valid LineRequest> items){}
public record ItemResponse(Long productId,String productName,int quantity,BigDecimal unitPrice,BigDecimal lineTotal){}
public record SaleResponse(Long id,Long branchId,String branchName,BigDecimal total,Instant createdAt,List<ItemResponse> items){
 static SaleResponse from(Sale s){return new SaleResponse(s.getId(),s.getBranch().getId(),s.getBranch().getName(),s.getTotal(),s.getCreatedAt(),
 s.getItems().stream().map(i->new ItemResponse(i.getProduct().getId(),i.getProduct().getName(),i.getQuantity(),i.getUnitPrice(),i.getLineTotal())).toList());}}
@PostMapping ResponseEntity<SaleResponse> create(@Valid @RequestBody SaleRequest r){
 var sale=service.create(r.branchId(),r.items().stream().map(i->new SaleService.Line(i.productId(),i.quantity())).toList());
 return ResponseEntity.status(201).body(SaleResponse.from(sale));}
@GetMapping List<SaleResponse> list(){return sales.findAllWithItems().stream().map(SaleResponse::from).toList();}
}
