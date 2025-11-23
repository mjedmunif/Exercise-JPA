package org.example.amazon.Service;


import lombok.RequiredArgsConstructor;
import org.example.amazon.Model.Merchant;
import org.example.amazon.Repository.MerchantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public List<Merchant> getMerchants(){
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant){
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer id , Merchant merchant){
        List<Merchant> checkMerchant = merchantRepository.findAll();
        boolean foundMerchant = false;
        for (Merchant m : checkMerchant){
            if (m.getId().equals(id)){
                foundMerchant = true;
                break;
            }
            if (!foundMerchant){
                return false;
            }
        }
        Merchant oldMerchant = merchantRepository.getById(id);
        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer id){
        List<Merchant> checkMerchant = merchantRepository.findAll();
        boolean foundMerchant = false;
        for (Merchant m : checkMerchant){
            if (m.getId().equals(id)){
                foundMerchant = true;
                break;
            }
            if (!foundMerchant){
                return false;
            }
        }
        Merchant merchant = merchantRepository.getById(id);
        merchantRepository.delete(merchant);
        return true;
    }
}
