package istad.com.project.mapper;

import istad.com.project.dto.ProductRequest;
import istad.com.project.dto.ProductResponse;
import istad.com.project.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring" , uses = {CategoryMapper.class})
public interface ProductMapper {
    ProductResponse mapToResponse(Product request);
    Product mapToProduct(ProductRequest request);
}
