package com.davidepinna.marketops.sales;
import com.davidepinna.marketops.catalog.*;import com.davidepinna.marketops.common.ApiException;import com.davidepinna.marketops.inventory.InventoryRepository;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.*;
@Service public class SaleService{
private final BranchRepository branches;private final ProductRepository products;private final InventoryRepository inventory;private final SaleRepository sales;
public SaleService(BranchRepository b,ProductRepository p,InventoryRepository i,SaleRepository s){branches=b;products=p;inventory=i;sales=s;}
public record Line(Long productId,int quantity){}
@Transactional public Sale create(Long branchId,List<Line> lines){
 var branch=branches.findById(branchId).orElseThrow(()->ApiException.notFound("BRANCH_NOT_FOUND","Branch not found"));
 if(lines==null||lines.isEmpty()) throw ApiException.badRequest("EMPTY_SALE","A sale needs at least one item");
 var merged=new LinkedHashMap<Long,Integer>();lines.forEach(l->merged.merge(l.productId(),l.quantity(),Integer::sum));
 var sale=new Sale(branch);
 for(var e:merged.entrySet()){
  if(e.getValue()<=0) throw ApiException.badRequest("INVALID_QUANTITY","Quantity must be positive");
  var product=products.findById(e.getKey()).orElseThrow(()->ApiException.notFound("PRODUCT_NOT_FOUND","Product not found"));
  var inv=inventory.findOne(branchId,e.getKey()).orElseThrow(()->ApiException.conflict("NOT_STOCKED","Product is not stocked at this branch"));
  if(inv.getQuantity()<e.getValue()) throw ApiException.conflict("INSUFFICIENT_STOCK","Insufficient stock for "+product.getName()+": available "+inv.getQuantity());
  inv.decrease(e.getValue());sale.addItem(new SaleItem(product,e.getValue()));}
 return sales.save(sale);}
}
