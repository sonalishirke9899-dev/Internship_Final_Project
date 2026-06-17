package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.ProductReview;
import sbi.company_mgnt.serviceimple.CreateProductReviewServiceImple;
import sbi.company_mgnt.serviceimple.DeleteProductReviewServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllProductReviewServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdProductReviewServiceImple;
import sbi.company_mgnt.serviceimple.UpdateProductReviewServiceImple;

@RestController
@RequestMapping("/productReview")
public class ProductReviewController {

    @Autowired
    private CreateProductReviewServiceImple createProductReviewServiceImple;

    @Autowired
    private FetchAllProductReviewServiceImple fetchAllProductReviewServiceImple;

    @Autowired
    private FetchByIdProductReviewServiceImple fetchByIdProductReviewServiceImple;

    @Autowired
    private UpdateProductReviewServiceImple updateProductReviewServiceImple;

    @Autowired
    private DeleteProductReviewServiceImple deleteProductReviewServiceImple;

    public ProductReviewController() {
        super();
    }

    public ProductReviewController(
            CreateProductReviewServiceImple createProductReviewServiceImple,
            FetchAllProductReviewServiceImple fetchAllProductReviewServiceImple,
            FetchByIdProductReviewServiceImple fetchByIdProductReviewServiceImple,
            UpdateProductReviewServiceImple updateProductReviewServiceImple,
            DeleteProductReviewServiceImple deleteProductReviewServiceImple) {

        super();
        this.createProductReviewServiceImple = createProductReviewServiceImple;
        this.fetchAllProductReviewServiceImple = fetchAllProductReviewServiceImple;
        this.fetchByIdProductReviewServiceImple = fetchByIdProductReviewServiceImple;
        this.updateProductReviewServiceImple = updateProductReviewServiceImple;
        this.deleteProductReviewServiceImple = deleteProductReviewServiceImple;
    }

    @GetMapping("/allProductReviews")
    public ResponseEntity<List<ProductReview>> getAllProductReviews() {

        List<ProductReview> list =
                fetchAllProductReviewServiceImple.fetchAllProductReviews();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singleProductReview/{id}")
    public ResponseEntity<ProductReview> getProductReviewById(
            @PathVariable int id) {

        ProductReview productReview =
                fetchByIdProductReviewServiceImple.fetchProductReviewById(id);

        return new ResponseEntity<>(productReview, HttpStatus.OK);
    }

    @PostMapping("/saveProductReview")
    public ResponseEntity<ProductReview> saveProductReview(
            @RequestBody ProductReview productReview) {

        ProductReview pr1 =
                createProductReviewServiceImple.addProductReview(productReview);

        return new ResponseEntity<>(pr1, HttpStatus.CREATED);
    }

    @PutMapping("/updateProductReview/{id}")
    public ResponseEntity<ProductReview> updateProductReview(
            @RequestBody ProductReview productReview,
            @PathVariable int id) {

        ProductReview pr1 =
                updateProductReviewServiceImple.updateProductReview(productReview, id);

        return new ResponseEntity<>(pr1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteProductReview/{id}")
    public void deleteProductReview(@PathVariable int id) {

        deleteProductReviewServiceImple.deleteProductReview(id);
    }
}