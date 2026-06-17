package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Product;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private CreateProductServiceImple createProductServiceImple;

    @Autowired
    private FetchAllProductServiceImple fetchAllProductServiceImple;

    @Autowired
    private FetchByIdProductServiceImple fetchByIdProductServiceImple;

    @Autowired
    private UpdateProductServiceImple updateProductServiceImple;

    @Autowired
    private DeleteProductServiceImple deleteProductServiceImple;
     

    public ProductController(CreateProductServiceImple createProductServiceImple,
			FetchAllProductServiceImple fetchAllProductServiceImple,
			FetchByIdProductServiceImple fetchByIdProductServiceImple,
			UpdateProductServiceImple updateProductServiceImple, DeleteProductServiceImple deleteProductServiceImple) {
		super();
		this.createProductServiceImple = createProductServiceImple;
		this.fetchAllProductServiceImple = fetchAllProductServiceImple;
		this.fetchByIdProductServiceImple = fetchByIdProductServiceImple;
		this.updateProductServiceImple = updateProductServiceImple;
		this.deleteProductServiceImple = deleteProductServiceImple;
	}

	public ProductController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(
                fetchAllProductServiceImple.fetchAllProducts(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdProductServiceImple.fetchProductById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
        return new ResponseEntity<>(
                createProductServiceImple.addProduct(product),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(
            @RequestBody Product product,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateProductServiceImple.updateProduct(product, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable int id) {
        deleteProductServiceImple.deleteProduct(id);
    }
}