package com.i_phone_sale.Controller;

import com.i_phone_sale.Repository.IPhoneSaleRepo;
import com.i_phone_sale.entity.IPhoneSale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/sales")
public class IPhoneSaleController {
    @Autowired
    public IPhoneSaleRepo salesRepo;

    @PostMapping
    public IPhoneSale createSale(@RequestBody IPhoneSale sale) {
        return salesRepo.save(sale);
    }

    @GetMapping
    public List<IPhoneSale> getAllSales(@RequestParam(required = false) String phoneModel) {
        if (phoneModel != null) {
            return salesRepo.findByPhoneModel(phoneModel);
        }
        return salesRepo.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<IPhoneSale> getSaleById(@PathVariable Long id) {
        Optional<IPhoneSale> sale = salesRepo.findById(id);
        return sale.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<IPhoneSale> updateSale(@PathVariable Long id, @RequestBody IPhoneSale saleDetails) {
        Optional<IPhoneSale> saleOptional = salesRepo.findById(id);
        if (saleOptional.isPresent()) {
            IPhoneSale sale = saleOptional.get();
            sale.setCustomerName(saleDetails.getCustomerName());
            sale.setPhoneModel(saleDetails.getPhoneModel());
            sale.setColor(saleDetails.getColor());
            sale.setStorageGb(saleDetails.getStorageGb());
            sale.setPrice(saleDetails.getPrice());
            sale.setSaleDate(saleDetails.getSaleDate());
            sale.setStoreLocation(saleDetails.getStoreLocation());
            return ResponseEntity.ok(salesRepo.save(sale));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSale(@PathVariable Long id) {
        if (salesRepo.existsById(id)) {
            salesRepo.deleteById(id);
            return ResponseEntity.ok("Sale deleted successfully!");
        }
        return ResponseEntity.notFound().build();
    }
}


