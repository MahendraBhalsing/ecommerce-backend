package com.mahendra.ecommerce.service;

import com.mahendra.ecommerce.dto.request.CategoryRequest;
import com.mahendra.ecommerce.dto.request.ProductRequest;
import com.mahendra.ecommerce.dto.response.CategoryResponse;
import com.mahendra.ecommerce.dto.response.PageResponse;
import com.mahendra.ecommerce.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    PageResponse<ProductResponse> listProducts(String search, Long categoryId, int page, int size);
    ProductResponse getProduct(Long id);
    ProductResponse createProduct(ProductRequest request);
    ProductResponse updateProduct(Long id, ProductRequest request);
    void deleteProduct(Long id);
    List<CategoryResponse> listCategories();
    CategoryResponse createCategory(CategoryRequest request);
}
