package com.davidepinna.marketops.inventory;
import com.davidepinna.marketops.catalog.*;import com.davidepinna.marketops.common.ApiException;import jakarta.validation.*;import jakarta.validation.constraints.*;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/inventory")
public class InventoryController{
private final InventoryRepository inventory;private final BranchRepository branches;private final ProductRepository products;
public InventoryController(InventoryRepository i,BranchRepository b,ProductRepository p){inventory=i;branches=b;products=p;}
public record InventoryRequest(@NotNull Long branchId,@NotNull Long productId,@Min(0) int quantity,@Min(0) int reorderLevel){}
public record InventoryResponse(Long id,Long branchId,String branchName,Long productId,String sku,String productName,int quantity,int reorderLevel,boolean lowStock){
 static InventoryResponse from(Inventory i){return new InventoryResponse(i.getId(),i.getBranch().getId(),i.getBranch().getName(),i.getProduct().getId(),i.getProduct().getSku(),i.getProduct().getName(),i.getQuantity(),i.getReorderLevel(),i.getQuantity()<=i.getReorderLevel());}}
@GetMapping List<InventoryResponse> list(@RequestParam Long branchId){return inventory.findByBranch(branchId).stream().map(InventoryResponse::from).toList();}
@PostMapping ResponseEntity<InventoryResponse> upsert(@Valid @RequestBody InventoryRequest r){
 var branch=branches.findById(r.branchId()).orElseThrow(()->ApiException.notFound("BRANCH_NOT_FOUND","Branch not found"));
 var product=products.findById(r.productId()).orElseThrow(()->ApiException.notFound("PRODUCT_NOT_FOUND","Product not found"));
 var inv=inventory.findOne(r.branchId(),r.productId()).orElseGet(()->new Inventory(branch,product,r.quantity(),r.reorderLevel()));
 inv.setQuantity(r.quantity());return ResponseEntity.status(201).body(InventoryResponse.from(inventory.save(inv)));}
}
