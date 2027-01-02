package com.davidepinna.marketops.inventory;import org.springframework.data.jpa.repository.*;import java.util.*;
public interface InventoryRepository extends JpaRepository<Inventory,Long>{
@Query("select i from Inventory i join fetch i.product join fetch i.branch where i.branch.id=:branchId order by i.product.name") List<Inventory> findByBranch(Long branchId);
@Query("select i from Inventory i join fetch i.product where i.branch.id=:branchId and i.product.id=:productId") Optional<Inventory> findOne(Long branchId,Long productId);
@Query("select i from Inventory i join fetch i.product join fetch i.branch where i.quantity<=i.reorderLevel order by i.quantity") List<Inventory> findLowStock();
}
