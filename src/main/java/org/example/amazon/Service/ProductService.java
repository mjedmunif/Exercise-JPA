package org.example.amazon.Service;

import lombok.RequiredArgsConstructor;
import org.example.amazon.Model.Category;
import org.example.amazon.Model.Product;
import org.example.amazon.Repository.CategoryRepository;
import org.example.amazon.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public boolean addProduct(Product product) {
        List<Category> checkedCategoryId = categoryRepository.findAll();
        boolean founded = false;
        for (Category c : checkedCategoryId) {
            if (c.getId().equals(product.getCategoryId())) {
                founded = true;
                break;
            }
        }
        if (!founded) {
            return false;
        }
        productRepository.save(product);
        return true;
    }

    public Integer updateProduct(Integer id , Product product){
        List<Category> checkedCategoryId = categoryRepository.findAll();
        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null){
            return 1; // product not found
        }
        boolean founded = false;
        for (Category c : checkedCategoryId){
            if (c.getId().equals(product.getCategoryId())){
                founded = true;
                break;
            }
        }
        if (!founded){
            return 2; // invalid category id
        }
        oldProduct.setName(product.getName());
        oldProduct.setCategoryId(product.getCategoryId());
        oldProduct.setPrice(product.getPrice());
        productRepository.save(oldProduct);
        return 0;
    }

    public boolean deleteCategoryId(Integer id){
        Product product = productRepository.getById(id);
        if (product == null){
            return false;
        }
        productRepository.delete(product);
        return true;
    }
}
