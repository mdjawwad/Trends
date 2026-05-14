package com.faisal.Trends.controller;

import com.faisal.Trends.model.Product;
import com.faisal.Trends.service.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {
@Autowired
    productService service;
    @GetMapping("/products")
    public List<Product> getAllProduct() {
        return service.getAllProduct();
    }

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable int id){
        return service.getProductById(id);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct (@RequestPart Product product,
                                         @RequestPart MultipartFile imageFile)  {
         try {
             Product prod1 = service.addProduct(product, imageFile);
             return new ResponseEntity<>(prod1, HttpStatus.CREATED);
         }
         catch(Exception e){
             return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
         }
    }
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageById(@PathVariable int productId){

         Product product = service.getProductById(productId);
        System.out.println(product);
         byte[] imageFile = product.getImgDate();

         return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImgType())).body(imageFile);
    }
}
