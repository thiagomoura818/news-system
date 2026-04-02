package br.cefetmg.petshop.service;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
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

    public Category findById(Long id){
        Category category = categoryRepository.findById(id).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return category;
    }

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public Category insert(Category category){
        category.setId(null);
        Category savedCategory = categoryRepository.save(category);

        return savedCategory;
    }

    public Category update(Long id, Category category){
        Category newCategory = this.findById(id);

        newCategory.setCategoryName(category.getCategoryName());
        return categoryRepository.save(newCategory);

    }

    public void deleteById(Long id){
        Category category = this.findById(id);
        if (category == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado uma categoria com o id: " + id);
        }

        categoryRepository.deleteById(id);
    }
}
