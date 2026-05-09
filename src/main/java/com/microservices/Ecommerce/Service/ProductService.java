package com.microservices.Ecommerce.Service;

import com.microservices.Ecommerce.dtos.ProductRequest;
import com.microservices.Ecommerce.dtos.ProductResponse;
import com.microservices.Ecommerce.model.Product;
import com.microservices.Ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public ProductResponse create(ProductRequest productRequest)
    {
        Product product=new Product();
        updateProductFromProductRequest(product,productRequest);
        Product savedProduct=productRepository.save(product);

        return mapToProductResponse(savedProduct);
    }

    private ProductResponse mapToProductResponse(Product savedProduct) {
        ProductResponse productResponse=new ProductResponse();
        productResponse.setProductId(savedProduct.getProductId());
        productResponse.setName(savedProduct.getName());
        productResponse.setImage(savedProduct.getImage());
        productResponse.setPrice(savedProduct.getPrice());
        productResponse.setCategory(savedProduct.getCategory());
        productResponse.setActive(savedProduct.getActive());
        productResponse.setDescription(savedProduct.getDescription());
        productResponse.setStockQuantity(savedProduct.getStockQuantity());
        return productResponse;
    }

    private void updateProductFromProductRequest(Product product, ProductRequest productRequest) {
       product.setName(productRequest.getName());
       product.setDescription(productRequest.getDescription());
       product.setImage(productRequest.getImage());
       product.setPrice(productRequest.getPrice());
       product.setCategory(productRequest.getCategory());
       product.setStockQuantity(productRequest.getStockQuantity());
    }


    public ProductResponse update(Long id, ProductRequest productRequest)
    {
        Product productInDb= productRepository.findById(id).orElse(null);
        if(productInDb==null)
            return null;
        updateProductFromProductRequest(productInDb,productRequest);
        Product updated= productRepository.save(productInDb);
        return  mapToProductResponse(updated);
    }

    public List<ProductResponse> getAllProducts(){
        List<Product> productList=productRepository.findByActiveTrue();
        return productList.stream().map(this::mapToProductResponse).toList();
    }


    public boolean deleteProduct(Long id){
        Product product=productRepository.findById(id).orElse(null);
        if(product==null)
            return false;
        product.setActive(false);
        productRepository.save(product);
        return  true;
    }

    public List<ProductResponse> search(String search)
    {
        return  productRepository.searchByKeyword("%"+ search.toLowerCase()+"%").stream().
                map(this::mapToProductResponse).toList();

    }

}
