package com.mostafa.ecommercejavaproject.mapper.category;

import com.mostafa.ecommercejavaproject.dto.category.AddCategoryRequest;
import com.mostafa.ecommercejavaproject.dto.category.CategoryResponse;
import com.mostafa.ecommercejavaproject.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toCategoryResponse(Category category);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "products", ignore = true)
    Category toCategory(AddCategoryRequest request);
}
