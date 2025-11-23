package org.example.amazon.Repository;

import org.example.amazon.Model.Merchant;
import org.example.amazon.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantStockRepository extends JpaRepository<MerchantStock, Integer> {

}
