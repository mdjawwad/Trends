package com.faisal.Trends.service;

import com.faisal.Trends.model.Product;
import com.faisal.Trends.repository.productRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
@Service
public class productService {
@Autowired
productRepo repo;
    public List<Product> getAllProduct(){
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(new Product());
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImgName(imageFile.getOriginalFilename());
        product.setImgType(imageFile.getContentType());
        product.setImgDate(imageFile.getBytes());
        return repo.save(product);
    }


}
