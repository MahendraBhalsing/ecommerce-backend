package com.mahendra.ecommerce.dto.response;

import com.mahendra.ecommerce.entity.Category;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoryResponse {
    private Long id;
    private String name;
    private String description;

    public static CategoryResponse from(Category c) {
        return CategoryResponse.builder().id(c.getId()).name(c.getName())
                .description(c.getDescription()).build();
    }
}
