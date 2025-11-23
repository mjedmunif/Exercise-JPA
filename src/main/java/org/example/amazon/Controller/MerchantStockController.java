package org.example.amazon.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.amazon.Api.ApiResponse;
import org.example.amazon.Model.Merchant;
import org.example.amazon.Model.MerchantStock;
import org.example.amazon.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchantStock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewMerchantStock(@RequestBody @Valid MerchantStock merchantStock , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
       int checked = merchantStockService.addMerchantStock(merchantStock);
        if (checked == 1){
            return ResponseEntity.status(404).body(new ApiResponse("Merchant not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added merchant stock successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable Integer id , @RequestBody @Valid MerchantStock merchantStock , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int checked = merchantStockService.updateMerchantStock(id , merchantStock);
        if (checked == 1){
            return ResponseEntity.status(404).body(new ApiResponse("merchant not found"));
        }
        if (checked == 2){
            return ResponseEntity.status(404).body(new ApiResponse("product not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated merchant stock successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable Integer id){
        boolean checked = merchantStockService.deleteMerchantStock(id);
        if (checked){
            return ResponseEntity.status(200).body(new ApiResponse("deleted merchant stock successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("merchant stock not found"));
    }
}
