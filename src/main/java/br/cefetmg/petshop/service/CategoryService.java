package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.dto.CategoryDto;
import br.cefetmg.petshop.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category findByIdCategory(Long id){
        return categoryRepository.findById(id).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public CategoryDto findById(Long id){
        Category category = findByIdCategory(id);

        CategoryDto categoryDto = CategoryDto.builder()
                .categoryName(category.getCategoryName()).id(category.getId()).build();

        return categoryDto;
    }

    public List<CategoryDto> findAll(){
        return categoryRepository.findAll().stream().map(
                category->CategoryDto.builder()
                        .id(category.getId())
                        .categoryName(category.getCategoryName())
                        .build())
                        .toList();
    }

    public CategoryDto insert(CategoryDto categoryDto){
        Category category = Category.builder()
                .categoryName(categoryDto.getCategoryName()).build();

        category = categoryRepository.save(category);
        categoryDto.setId(category.getId());

        return categoryDto;
    }

    public CategoryDto update(CategoryDto categoryDto){
        Category newCategory = findByIdCategory(categoryDto.getId());
        newCategory.setCategoryName(categoryDto.getCategoryName());

        categoryRepository.save(newCategory);

        return categoryDto;
    }

    public void deleteById(Long id){
        Category category = findByIdCategory(id);

        categoryRepository.deleteById(id);
    }
}
