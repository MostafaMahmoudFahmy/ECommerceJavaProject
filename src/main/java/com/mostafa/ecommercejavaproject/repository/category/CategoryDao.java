package com.mostafa.ecommercejavaproject.repository.category;


import com.mostafa.ecommercejavaproject.model.Category;

import java.util.List;

public interface CategoryDao {
    List<Category> findAll();

    void save(Category category);

    Category findById(Integer id);

    void deleteById(Integer id);

    void updateActiveById(Integer id, boolean active);
}
