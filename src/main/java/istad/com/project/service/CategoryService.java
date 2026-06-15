package istad.com.project.service;

import istad.com.project.dto.CategoryDeleteRequest;
import istad.com.project.dto.CategoryRequest;
import istad.com.project.dto.CategoryResponse;
import istad.com.project.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    CategoryResponse updateCategory(CategoryRequest request);
//    void deleteCategory(Integer id);
    CategoryResponse deleteCategory(Integer id, CategoryDeleteRequest request);
    // get all with Pagination ( follow products sample )
    Page<CategoryResponse> findAllcategory(Pageable pageable);

    // soft delete category ( changing the value of isDeleted )

//    List<CategoryResponse> findAll();
    CategoryResponse findById(Integer id);
    List<CategoryResponse> findByName(String name);
}
