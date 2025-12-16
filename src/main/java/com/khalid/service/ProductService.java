package com.khalid.service;

import com.khalid.entity.Product;
import com.khalid.entity.Seller;
import com.khalid.exceptions.ProductException;
import com.khalid.request.CreateProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    public Product createPRoduct(CreateProductRequest req, Seller seller);
    public void deleteProduct(Long productId) throws ProductException;
    public Product updateProduct(Long productId, Product product) throws ProductException;
    public Product findProductById(Long productId) throws ProductException;
    List<Product> searchProducts();
    public Page<Product> getAllProducts(String category, String brand, String colors, String sizes, Integer minPrice,
                                        Integer maxPrice, Integer minDiscount, String sort, String Stock,
                                        Integer pageNumber);

    List<Product> getProductBySellerId(Long sellerId);

}
