package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.serviceimple.CreateSubCategoryServiceImple;
import sbi.company_mgnt.serviceimple.DeleteSubCategoryServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllSubCategoryServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdSubCategoryServiceImple;
import sbi.company_mgnt.serviceimple.UpdateSubCategoryServiceImple;

@RestController
@RequestMapping("/subCategory")
public class SubCategoryController {

    @Autowired
    private CreateSubCategoryServiceImple createSubCategoryServiceImple;

    @Autowired
    private FetchAllSubCategoryServiceImple fetchAllSubCategoryServiceImple;

    @Autowired
    private FetchByIdSubCategoryServiceImple fetchByIdSubCategoryServiceImple;

    @Autowired
    private UpdateSubCategoryServiceImple updateSubCategoryServiceImple;

    @Autowired
    private DeleteSubCategoryServiceImple deleteSubCategoryServiceImple;

    public SubCategoryController() {
        super();
    }

    public SubCategoryController(
            CreateSubCategoryServiceImple createSubCategoryServiceImple,
            FetchAllSubCategoryServiceImple fetchAllSubCategoryServiceImple,
            FetchByIdSubCategoryServiceImple fetchByIdSubCategoryServiceImple,
            UpdateSubCategoryServiceImple updateSubCategoryServiceImple,
            DeleteSubCategoryServiceImple deleteSubCategoryServiceImple) {

        super();
        this.createSubCategoryServiceImple = createSubCategoryServiceImple;
        this.fetchAllSubCategoryServiceImple = fetchAllSubCategoryServiceImple;
        this.fetchByIdSubCategoryServiceImple = fetchByIdSubCategoryServiceImple;
        this.updateSubCategoryServiceImple = updateSubCategoryServiceImple;
        this.deleteSubCategoryServiceImple = deleteSubCategoryServiceImple;
    }

    @GetMapping("/allSubCategories")
    public ResponseEntity<List<SubCategory>> getAllSubCategories() {

        List<SubCategory> list =
                fetchAllSubCategoryServiceImple.fetchAllSubCategories();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singleSubCategory/{id}")
    public ResponseEntity<SubCategory> getSubCategoryById(
            @PathVariable int id) {

        SubCategory subCategory =
                fetchByIdSubCategoryServiceImple.fetchSubCategoryById(id);

        return new ResponseEntity<>(subCategory, HttpStatus.OK);
    }

    @PostMapping("/saveSubCategory")
    public ResponseEntity<SubCategory> saveSubCategory(
            @RequestBody SubCategory subCategory) {

        SubCategory s1 =
                createSubCategoryServiceImple.addSubCategory(subCategory);

        return new ResponseEntity<>(s1, HttpStatus.CREATED);
    }

    @PutMapping("/updateSubCategory/{id}")
    public ResponseEntity<SubCategory> updateSubCategory(
            @RequestBody SubCategory subCategory,
            @PathVariable int id) {

        SubCategory s1 =
                updateSubCategoryServiceImple.updateSubCategory(subCategory, id);

        return new ResponseEntity<>(s1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteSubCategory/{id}")
    public void deleteSubCategory(@PathVariable int id) {

        deleteSubCategoryServiceImple.deleteSubCategory(id);
    }
}