package istad.com.project.service;

import istad.com.project.dto.ProductRequest;
import istad.com.project.dto.ProductResponse;
import istad.com.project.dto.UpdateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest product);
    ProductResponse updateProduct(Integer id, UpdateProductRequest request);
    boolean deleteProduct(Integer id);

    // find all product normal
//    List<ProductResponse> findAllProducts();

    // for the pagination support when get all products
    Page<ProductResponse> findAllProducts(Pageable pageable);

    // Page<ProductResponse> name(String keywords, Pageable page);
    ProductResponse findProductById(Integer id);


}