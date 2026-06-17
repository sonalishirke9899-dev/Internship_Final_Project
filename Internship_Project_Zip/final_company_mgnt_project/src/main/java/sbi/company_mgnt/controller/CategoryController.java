package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CreateCategoryServiceImple
            createCategoryServiceImple;

    @Autowired
    private UpdateCategoryServiceImple
            updateCategoryServiceImple;

    @Autowired
    private DeleteCategoryServiceImple
            deleteCategoryServiceImple;

    @Autowired
    private FetchByIdCategoryServiceImple
            fetchByIdCategoryServiceImple;

    @Autowired
    private FetchAllCategoryServiceImple
            fetchAllCategoryServiceImple;

    @GetMapping("/allCategories")
    public ResponseEntity<List<Category>>
    getAllCategories() {

        List<Category> categoryList =
                fetchAllCategoryServiceImple
                        .fetchAllCategories();

        return new ResponseEntity<>(
                categoryList,
                HttpStatus.OK);
    }

    @GetMapping("/singleCategory/{id}")
    public ResponseEntity<Category>
    getCategoryById(
            @PathVariable int id) {

        Category c1 =
                fetchByIdCategoryServiceImple
                        .fetchCategoryById(id);

        return new ResponseEntity<>(
                c1,
                HttpStatus.OK);
    }

    @PostMapping("/saveCategory")
    public ResponseEntity<Category>
    saveCategory(
            @RequestBody Category category) {

        Category c1 =
                createCategoryServiceImple
                        .addCategory(category);

        return new ResponseEntity<>(
                c1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateCategory/{id}")
    public ResponseEntity<Category>
    updateCategory(
            @RequestBody Category category,
            @PathVariable int id) {

        Category c1 =
                updateCategoryServiceImple
                        .updateCategory(category, id);

        return new ResponseEntity<>(
                c1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteCategory/{id}")
    public void deleteCategory(
            @PathVariable int id) {

        deleteCategoryServiceImple
                .deleteCategory(id);
    }
}