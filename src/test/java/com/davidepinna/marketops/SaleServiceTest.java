package com.davidepinna.marketops;
import com.davidepinna.marketops.catalog.*;import com.davidepinna.marketops.common.ApiException;import com.davidepinna.marketops.inventory.*;import com.davidepinna.marketops.sales.*;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import java.util.*;import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
class SaleServiceTest{
@Test void saleDecrementsStockAndTotals(){
 var branches=mock(BranchRepository.class);var products=mock(ProductRepository.class);var inventory=mock(InventoryRepository.class);var sales=mock(SaleRepository.class);
 var branch=new Branch("Höngg","Zürich");var product=new Product("CAF-001","Coffee","Coffee",new BigDecimal("18.90"));
 var inv=new Inventory(branch,product,10,2);
 when(branches.findById(1L)).thenReturn(Optional.of(branch));when(products.findById(2L)).thenReturn(Optional.of(product));
 when(inventory.findOne(1L,2L)).thenReturn(Optional.of(inv));when(sales.save(any())).thenAnswer(a->a.getArgument(0));
 var sale=new SaleService(branches,products,inventory,sales).create(1L,List.of(new SaleService.Line(2L,3)));
 assertEquals(7,inv.getQuantity());assertEquals(new BigDecimal("56.70"),sale.getTotal());}
@Test void insufficientStockIsRejected(){
 var branches=mock(BranchRepository.class);var products=mock(ProductRepository.class);var inventory=mock(InventoryRepository.class);var sales=mock(SaleRepository.class);
 var branch=new Branch("Höngg","Zürich");var product=new Product("CAF-001","Coffee","Coffee",new BigDecimal("18.90"));
 when(branches.findById(1L)).thenReturn(Optional.of(branch));when(products.findById(2L)).thenReturn(Optional.of(product));
 when(inventory.findOne(1L,2L)).thenReturn(Optional.of(new Inventory(branch,product,1,0)));
 var service=new SaleService(branches,products,inventory,sales);
 var ex=assertThrows(ApiException.class,()->service.create(1L,List.of(new SaleService.Line(2L,2))));
 assertEquals("INSUFFICIENT_STOCK",ex.code());}
}
