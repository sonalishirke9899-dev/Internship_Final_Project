package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/subCategory")
public class SubCategoryController {

    @Autowired
    private CreateSubCategoryServiceImple
            createSubCategoryServiceImple;

    @Autowired
    private UpdateSubCategoryServiceImple
            updateSubCategoryServiceImple;

    @Autowired
    private DeleteSubCategoryServiceImple
            deleteSubCategoryServiceImple;

    @Autowired
    private FetchByIdSubCategoryServiceImple
            fetchByIdSubCategoryServiceImple;

    @Autowired
    private FetchAllSubCategoryServiceImple
            fetchAllSubCategoryServiceImple;

    @GetMapping("/allSubCategories")
    public ResponseEntity<List<SubCategory>>
    getAllSubCategories() {

        List<SubCategory> list =
                fetchAllSubCategoryServiceImple
                        .fetchAllSubCategories();

        return new ResponseEntity<>(
                list,
                HttpStatus.OK);
    }

    @GetMapping("/singleSubCategory/{id}")
    public ResponseEntity<SubCategory>
    getSubCategoryById(
            @PathVariable int id) {

        SubCategory s1 =
                fetchByIdSubCategoryServiceImple
                        .fetchSubCategoryById(id);

        return new ResponseEntity<>(
                s1,
                HttpStatus.OK);
    }

    @PostMapping("/saveSubCategory")
    public ResponseEntity<SubCategory>
    saveSubCategory(
            @RequestBody SubCategory subCategory) {

        SubCategory s1 =
                createSubCategoryServiceImple
                        .addSubCategory(subCategory);

        return new ResponseEntity<>(
                s1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateSubCategory/{id}")
    public ResponseEntity<SubCategory>
    updateSubCategory(
            @RequestBody SubCategory subCategory,
            @PathVariable int id) {

        SubCategory s1 =
                updateSubCategoryServiceImple
                        .updateSubCategory(
                                subCategory, id);

        return new ResponseEntity<>(
                s1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteSubCategory/{id}")
    public void deleteSubCategory(
            @PathVariable int id) {

        deleteSubCategoryServiceImple
                .deleteSubCategory(id);
    }
}