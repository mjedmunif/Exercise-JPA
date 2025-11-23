package org.example.amazon.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.amazon.Api.ApiResponse;
import org.example.amazon.Model.Merchant;
import org.example.amazon.Service.MerchantService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("added merchant successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable Integer id , @RequestBody Merchant merchant , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated = merchantService.updateMerchant(id , merchant);
        if (!updated){
            return ResponseEntity.status(400).body(new ApiResponse("merchant not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated merchant successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id){
        boolean deleted = merchantService.deleteMerchant(id);

        if (!deleted){
            return ResponseEntity.status(404).body(new ApiResponse("merchant not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
    }
}
