package istad.com.project.service;

import istad.com.project.advisor.ResourceAlreadyExistException;
import istad.com.project.dto.CategoryDeleteRequest;
import istad.com.project.dto.CategoryRequest;
import istad.com.project.dto.CategoryResponse;
import istad.com.project.entity.Category;
import istad.com.project.mapper.CategoryMapper;
import istad.com.project.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImple implements CategoryService{
    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;
    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        // map from request to entity
        Category category = categoryMapper.toEntity(request);
        // derived query
        if(categoryRepository.existsByName(request.name())){
            throw new ResourceAlreadyExistException("Category with name = "+request.name()+" already exists");
        }
        var newCategory = categoryRepository.save(category);
        return categoryMapper.mapToResponse(newCategory);
    }

    @Override
    public CategoryResponse updateCategory(CategoryRequest request) {
        return null;
    }

//    @Override
//    public void deleteCategory(Integer id) {
//        if(!categoryRepository.existsById(id)) {
//            throw new NoSuchElementException("Category with id = " + id + " does not exist");
//        }
//        categoryRepository.deleteById(id);
//    }

    @Override
    public CategoryResponse deleteCategory(Integer id, CategoryDeleteRequest request) {
        var existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category with ID = " + id + " not found"));

        existingCategory.setIsDeleted(request.isDeleted());
        categoryRepository.save(existingCategory);
        return categoryMapper.mapToResponse(existingCategory);
    }


//    @Override
//    public List<CategoryResponse> findAll() {
//        return categoryRepository.findAll()
//                .stream()
//                .map(categoryMapper::mapToResponse)
//                .toList();
//    }

    @Override
    public Page<CategoryResponse> findAllcategory(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::mapToResponse);
    }

    @Override
    public CategoryResponse findById(Integer id) {
        var category = categoryRepository.findById(id)
                .orElseThrow(()-> new NoSuchElementException("Category with ID = "+id+" not found"));

        return categoryMapper.mapToResponse(category);
    }

    @Override
    public List<CategoryResponse> findByName(String name) {
        return categoryRepository.findByNameContainingIgnoreCaseAndIsDeletedFalse(name)
                .stream()
                .map(categoryMapper::mapToResponse)
                .toList();
    }
}
