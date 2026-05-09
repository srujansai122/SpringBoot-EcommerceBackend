package com.microservices.Ecommerce.Controller;

import com.microservices.Ecommerce.Service.ProductService;
import com.microservices.Ecommerce.dtos.ProductRequest;
import com.microservices.Ecommerce.dtos.ProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("/products")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest productRequest){

        ProductResponse productResponse=productService.create(productRequest);
        return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
    }

    @PutMapping("/products/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long productId,@RequestBody ProductRequest productRequest)
    {
        ProductResponse productResponse=productService.update(productId,productRequest);
        if(productResponse==null)
            return ResponseEntity.notFound().build();
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(),HttpStatus.OK);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean isDeleted= productService.deleteProduct(id);
        if(isDeleted==false)
            return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<ProductResponse>> search(@RequestParam String keyword)
    {
        return ResponseEntity.ok().body(productService.search(keyword));
    }
}
