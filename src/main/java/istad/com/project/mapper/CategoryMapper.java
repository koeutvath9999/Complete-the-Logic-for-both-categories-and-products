package istad.com.project.mapper;

import istad.com.project.dto.CategoryRequest;
import istad.com.project.dto.CategoryResponse;
import istad.com.project.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" )
public interface CategoryMapper {
    CategoryResponse mapToResponse(Category category);
    Category toEntity(CategoryRequest request);
}
