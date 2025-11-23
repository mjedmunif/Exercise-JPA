package org.example.amazon.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.amazon.Api.ApiResponse;
import org.example.amazon.Model.User;
import org.example.amazon.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUser());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewUser(@RequestBody @Valid User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addNewUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("added new user successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id , @RequestBody @Valid User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated = userService.updateUser(id, user);
        if (updated){
        return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean deleted = userService.deleteUser(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted user successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user not found"));
    }


    @GetMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> purchased(@PathVariable Integer productId , @PathVariable Integer merchantId , @PathVariable Integer userId){
        int check = userService.purchased(productId , merchantId , userId);
        if (check == 1){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("product not found"));
        }
        if (check == 3){
            return ResponseEntity.status(404).body(new ApiResponse("merchant not found"));
        }
        if (check == 4){
            return ResponseEntity.status(404).body(new ApiResponse("no relation between merchant and product"));
        }
        if (check == 5){
            return ResponseEntity.status(404).body(new ApiResponse("stock empty"));
        }
        if (check == 6){
            return ResponseEntity.status(404).body(new ApiResponse("you dont have enough balance"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("purchased successfully"));
    }

    @PostMapping("/return/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> returnProduct (@PathVariable Integer productId , @PathVariable Integer userId , @PathVariable Integer merchantId , @RequestBody String message ){
        int check = userService.returnProduct(productId, userId, merchantId , message);
        if (check == 1){
            return ResponseEntity.status(400).body(new ApiResponse("not accepted"));
        }
        if (check == 2){
            return ResponseEntity.status(404).body(new ApiResponse("user not found"));
        }
        if (check == 3){
            return ResponseEntity.status(404).body(new ApiResponse("product not found"));
        }
        if (check == 4){
            return ResponseEntity.status(404).body(new ApiResponse("merchant not found"));
        }
        if (check == 5){
            return ResponseEntity.status(404).body(new ApiResponse("no relation between product and merchant"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("return successful"));
    }

}
