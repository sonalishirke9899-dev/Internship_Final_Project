package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.serviceimple.CreateCategoryServiceImple;
import sbi.company_mgnt.serviceimple.DeleteCategoryServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllCategoryServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdCategoryServiceImple;
import sbi.company_mgnt.serviceimple.UpdateCategoryServiceImple;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CreateCategoryServiceImple createCategoryServiceImple;

    @Autowired
    private FetchAllCategoryServiceImple fetchAllCategoryServiceImple;

    @Autowired
    private FetchByIdCategoryServiceImple fetchByIdCategoryServiceImple;

    @Autowired
    private UpdateCategoryServiceImple updateCategoryServiceImple;

    @Autowired
    private DeleteCategoryServiceImple deleteCategoryServiceImple;

    public CategoryController() {
        super();
    }

    public CategoryController(
            CreateCategoryServiceImple createCategoryServiceImple,
            FetchAllCategoryServiceImple fetchAllCategoryServiceImple,
            FetchByIdCategoryServiceImple fetchByIdCategoryServiceImple,
            UpdateCategoryServiceImple updateCategoryServiceImple,
            DeleteCategoryServiceImple deleteCategoryServiceImple) {

        super();
        this.createCategoryServiceImple = createCategoryServiceImple;
        this.fetchAllCategoryServiceImple = fetchAllCategoryServiceImple;
        this.fetchByIdCategoryServiceImple = fetchByIdCategoryServiceImple;
        this.updateCategoryServiceImple = updateCategoryServiceImple;
        this.deleteCategoryServiceImple = deleteCategoryServiceImple;
    }

    @GetMapping("/allCategories")
    public ResponseEntity<List<Category>> getAllCategories() {

        List<Category> list =
                fetchAllCategoryServiceImple.fetchAllCategories();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singleCategory/{id}")
    public ResponseEntity<Category> getCategoryById(
            @PathVariable int id) {

        Category category =
                fetchByIdCategoryServiceImple.fetchCategoryById(id);

        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PostMapping("/saveCategory")
    public ResponseEntity<Category> saveCategory(
            @RequestBody Category category) {

        Category c1 =
                createCategoryServiceImple.addCategory(category);

        return new ResponseEntity<>(c1, HttpStatus.CREATED);
    }

    @PutMapping("/updateCategory/{id}")
    public ResponseEntity<Category> updateCategory(
            @RequestBody Category category,
            @PathVariable int id) {

        Category c1 =
                updateCategoryServiceImple.updateCategory(category, id);

        return new ResponseEntity<>(c1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteCategory/{id}")
    public void deleteCategory(@PathVariable int id) {

        deleteCategoryServiceImple.deleteCategory(id);
    }
}