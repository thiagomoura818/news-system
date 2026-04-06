package br.cefetmg.petshop.controller;

import br.cefetmg.petshop.model.Category;
import br.cefetmg.petshop.model.Journalist;
import br.cefetmg.petshop.model.dto.CategoryDto;
import br.cefetmg.petshop.service.CategoryService;
import br.cefetmg.petshop.service.JournalistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> findById(@PathVariable Long id){
        CategoryDto category = categoryService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(category);
    }

    @GetMapping("")
    public ResponseEntity<List<CategoryDto>> findAll(){
        List<CategoryDto> categoryList = categoryService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(categoryList);
    }

    @PostMapping("")
    public ResponseEntity<CategoryDto> insert(@RequestBody @Valid CategoryDto category){
        CategoryDto createdCategory = categoryService.insert(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    @PutMapping("")
    public ResponseEntity<CategoryDto> update(@RequestBody CategoryDto category){
        CategoryDto updatedCategory = categoryService.update(category);
        return ResponseEntity.status(HttpStatus.OK).body(updatedCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        categoryService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
