package istad.com.project.dto;

public record UpdateProductRequest(
        String name,
        String description ,
        Float price
) {
}