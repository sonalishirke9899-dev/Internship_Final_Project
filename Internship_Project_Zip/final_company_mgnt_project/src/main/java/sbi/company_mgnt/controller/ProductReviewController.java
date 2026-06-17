package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/productReview")
public class ProductReviewController {

    @Autowired
    private CreateProductReviewServiceImple
            createProductReviewServiceImple;

    @Autowired
    private UpdateProductReviewServiceImple
            updateProductReviewServiceImple;

    @Autowired
    private DeleteProductReviewServiceImple
            deleteProductReviewServiceImple;

    @Autowired
    private FetchByIdProductReviewServiceImple
            fetchByIdProductReviewServiceImple;

    @Autowired
    private FetchAllProductReviewServiceImple
            fetchAllProductReviewServiceImple;

    @GetMapping("/allProductReviews")
    public ResponseEntity<List<ProductReview>>
    getAllProductReviews() {

        List<ProductReview> list =
                fetchAllProductReviewServiceImple
                        .fetchAllProductReviews();

        return new ResponseEntity<>(
                list,
                HttpStatus.OK);
    }

    @GetMapping("/singleProductReview/{id}")
    public ResponseEntity<ProductReview>
    getProductReviewById(
            @PathVariable int id) {

        ProductReview pr1 =
                fetchByIdProductReviewServiceImple
                        .fetchProductReviewById(id);

        return new ResponseEntity<>(
                pr1,
                HttpStatus.OK);
    }

    @PostMapping("/saveProductReview")
    public ResponseEntity<ProductReview>
    saveProductReview(
            @RequestBody ProductReview productReview) {

        ProductReview pr1 =
                createProductReviewServiceImple
                        .addProductReview(productReview);

        return new ResponseEntity<>(
                pr1,
                HttpStatus.CREATED);
    }

    @PutMapping("/updateProductReview/{id}")
    public ResponseEntity<ProductReview>
    updateProductReview(
            @RequestBody ProductReview productReview,
            @PathVariable int id) {

        ProductReview pr1 =
                updateProductReviewServiceImple
                        .updateProductReview(productReview, id);

        return new ResponseEntity<>(
                pr1,
                HttpStatus.OK);
    }

    @DeleteMapping("/deleteProductReview/{id}")
    public void deleteProductReview(
            @PathVariable int id) {

        deleteProductReviewServiceImple
                .deleteProductReview(id);
    }
}