package org.example.amazon.Service;

import lombok.RequiredArgsConstructor;
import org.example.amazon.Api.ApiResponse;
import org.example.amazon.Model.Merchant;
import org.example.amazon.Model.MerchantStock;
import org.example.amazon.Model.Product;
import org.example.amazon.Model.User;
import org.example.amazon.Repository.MerchantRepository;
import org.example.amazon.Repository.MerchantStockRepository;
import org.example.amazon.Repository.ProductRepository;
import org.example.amazon.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MerchantRepository merchantRepository;
    private final MerchantStockRepository merchantStockRepository;

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public void addNewUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id , User user){
        User oldUser = userRepository.getById(id);
        if (oldUser == null){
            return false;
        }
        oldUser.setBalance(user.getBalance());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setRole(user.getRole());
        oldUser.setUsername(user.getUsername());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
       User deleted = userRepository.getById(id);
       if (deleted == null){
           return false;
       }
       userRepository.delete(deleted);
       return true;
    }

    public Integer purchased(Integer userId , Integer productId , Integer merchantId){
        List<User> checkUserId = userRepository.findAll();
        List<Product> checkProductId = productRepository.findAll();
        List<Merchant> checkMerchantId = merchantRepository.findAll();
        List<MerchantStock> checkRelation = merchantStockRepository.findAll();
        User user = null;
        Product product = null;
        Merchant merchant = null;
        MerchantStock relation = null;

        for (User u : checkUserId){
            if (u.getId().equals(userId)){
                user = u;
                break;
            }
        }
        if (user == null){
            return 1;
        }
        for (Product p : checkProductId){
            if (p.getId().equals(productId)){
                product = p;
                break;
            }
        }
        if (product == null){
            return 2;
        }
        for (Merchant m : checkMerchantId){
            if (m.getId().equals(merchantId)){
                merchant = m;
                break;
            }
        }
        if (merchant == null){
            return 3;
        }
        for (MerchantStock ms : checkRelation){
            if (ms.getProductId().equals(productId) && ms.getMerchantId().equals(merchantId)){
                relation = ms;
                break;
            }
        }
        if (relation == null){
            return 4;
        }
        if (relation.getStock() <= 0){
            return 5;
        }
        if (user.getBalance() < product.getPrice()){
            return 6;
        }
        relation.setStock(relation.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        merchantStockRepository.save(relation);
        userRepository.save(user);
        return 0;
    }

    public int returnProduct(Integer merchantId , Integer productId , Integer userId , String reason){
        List<String> allowReasons = new ArrayList<>();
        allowReasons.add("not working");
        allowReasons.add("wrong color");
        allowReasons.add("damaged");
        if (!allowReasons.contains(reason.toLowerCase())){
            return 1;
        }
        List<User> checkUserId = userRepository.findAll();
        List<Product> checkProductId = productRepository.findAll();
        List<Merchant> checkMerchantId = merchantRepository.findAll();
        List<MerchantStock> checkRelation = merchantStockRepository.findAll();
        User user = null;
        Product product = null;
        Merchant merchant = null;
        MerchantStock relation = null;

        for (User u : checkUserId){
            if (u.getId().equals(userId)){
                user = u;
                break;
            }
        }
        if (user == null){
            return 2;
        }
        for (Product p : checkProductId){
            if (p.getId().equals(productId)){
                product = p;
                break;
            }
        }
        if (product == null){
            return 3;
        }
        for (Merchant m : checkMerchantId){
            if (m.getId().equals(merchantId)){
                merchant = m;
                break;
            }
        }
        if (merchant == null){
            return 4;
        }
        for (MerchantStock ms : checkRelation){
            if (ms.getProductId().equals(productId) && ms.getMerchantId().equals(merchantId)){
                relation = ms;
                break;
            }
        }
        if (relation == null){
            return 5;
        }
        relation.setStock(relation.getStock() + 1);
        user.setBalance(user.getBalance() + product.getPrice());
        merchantStockRepository.save(relation);
        userRepository.save(user);
        return 0;
    }


}
