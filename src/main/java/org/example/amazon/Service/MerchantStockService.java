package org.example.amazon.Service;


import lombok.RequiredArgsConstructor;
import org.example.amazon.Model.Merchant;
import org.example.amazon.Model.MerchantStock;
import org.example.amazon.Model.Product;
import org.example.amazon.Repository.MerchantRepository;
import org.example.amazon.Repository.MerchantStockRepository;
import org.example.amazon.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final MerchantRepository merchantRepository;
    private final ProductRepository productRepository;


    public List<MerchantStock> getAllMerchantStock(){
        return merchantStockRepository.findAll();
    }

    public int addMerchantStock(MerchantStock merchantStock){
        List<Product> checkProductId = productRepository.findAll();
        boolean foundProduct = false;
        for (Product m : checkProductId){
            if (m.getId().equals(merchantStock.getProductId())){
                foundProduct = true;
                break;
            }
        }
        List<Merchant> checkMerchantId = merchantRepository.findAll();
        boolean foundMerchant = false;
        for (Merchant m : checkMerchantId){
            if (m.getId().equals(merchantStock.getMerchantId())){
                foundMerchant = true;
                break;
            }
        }
        if (!foundMerchant){
            return 1;
        }
        if (!foundProduct){
            return 2;
        }
        merchantStockRepository.save(merchantStock);
        return 0;
    }

    public Integer updateMerchantStock(Integer id , MerchantStock merchantStock){
        List<Product> checkProductId = productRepository.findAll();
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);
        boolean foundProductId = false;
        for (Product m : checkProductId){
            if (m.getId().equals(merchantStock.getProductId())){
                foundProductId = true;
                break;
            }
        }
        List<Merchant> checkMerchantId = merchantRepository.findAll();
        boolean foundMerchant = false;
        for (Merchant m : checkMerchantId){
            if (m.getId().equals(merchantStock.getMerchantId())){
                foundMerchant = true;
                break;
            }
        }
        if (!foundMerchant){
            return 1;
        }
        if (!foundProductId){
            return 2;
        }
        oldMerchantStock.setStock(merchantStock.getStock());
        oldMerchantStock.setMerchantId(merchantStock.getMerchantId());
        oldMerchantStock.setProductId(merchantStock.getProductId());
        merchantStockRepository.save(oldMerchantStock);
        return 0;
    }

    public boolean deleteMerchantStock(Integer id){
        MerchantStock merchantStock = merchantStockRepository.getById(id);
        if (merchantStock == null){
            return false;
        }
        merchantStockRepository.delete(merchantStock);
        return true;
    }
}
