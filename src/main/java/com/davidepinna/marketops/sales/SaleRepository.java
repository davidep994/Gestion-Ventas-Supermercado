package com.davidepinna.marketops.sales;
import org.springframework.data.jpa.repository.*;
import java.math.BigDecimal;
import java.util.*;
public interface SaleRepository extends JpaRepository<Sale,Long>{
 @Query("select distinct s from Sale s join fetch s.branch left join fetch s.items i left join fetch i.product order by s.id")
 List<Sale> findAllWithItems();
 @Query("select coalesce(sum(s.total),0) from Sale s") BigDecimal sumTotal();
 @Query(value="select p.name, sum(si.quantity) as qty, sum(si.line_total) as revenue from sale_items si join products p on p.id=si.product_id group by p.name order by qty desc limit 5",nativeQuery=true)
 List<Object[]> topProducts();
}
