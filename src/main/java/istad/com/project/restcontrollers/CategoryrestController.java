package istad.com.project.restcontrollers;

import istad.com.project.dto.CategoryDeleteRequest;
import istad.com.project.dto.CategoryRequest;
import istad.com.project.dto.CategoryResponse;
import istad.com.project.dto.ProductResponse;
import istad.com.project.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryrestController {
    private final CategoryService categoryService;

    @GetMapping
    public Page<CategoryResponse> getCategories(Pageable pageable) {
        return categoryService.findAllcategory(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody CategoryRequest request){
        return categoryService.createCategory(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public CategoryResponse deleteCategory(@PathVariable Integer id, @RequestBody CategoryDeleteRequest request){
        return categoryService.deleteCategory(id, request);
    }
    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id) {
        return categoryService.findById(id);
    }
}
