package org.example.amazon.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.amazon.Api.ApiResponse;
import org.example.amazon.Model.Product;
import org.example.amazon.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProduct(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewProducts(@RequestBody @Valid Product product , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean product1 = productService.addProduct(product);
        if (!product1){
            return ResponseEntity.status(404).body(new ApiResponse("not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("added new product successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id ,@RequestBody @Valid Product product , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int check = productService.updateProduct(id , product);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("product not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("category id not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){
        boolean delete = productService.deleteCategoryId(id);
        if (!delete){
            return ResponseEntity.status(404).body("product not found");
        }
        return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
    }
}
