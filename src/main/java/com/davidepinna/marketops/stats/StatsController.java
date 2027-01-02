package com.davidepinna.marketops.stats;
import com.davidepinna.marketops.catalog.*;import com.davidepinna.marketops.inventory.*;import com.davidepinna.marketops.sales.SaleRepository;
import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;import java.util.List;
@RestController @RequestMapping("/api/stats")
public class StatsController{
private final SaleRepository sales;private final ProductRepository products;private final BranchRepository branches;private final InventoryRepository inventory;
public StatsController(SaleRepository s,ProductRepository p,BranchRepository b,InventoryRepository i){sales=s;products=p;branches=b;inventory=i;}
public record TopProduct(String name,long quantity,BigDecimal revenue){}
public record Stats(long branches,long products,long sales,BigDecimal revenue,long lowStock,List<TopProduct> topProducts){}
@GetMapping Stats stats(){return new Stats(branches.count(),products.count(),sales.count(),sales.sumTotal(),inventory.findLowStock().size(),
 sales.topProducts().stream().map(r->new TopProduct((String)r[0],((Number)r[1]).longValue(),(BigDecimal)r[2])).toList());}
}
