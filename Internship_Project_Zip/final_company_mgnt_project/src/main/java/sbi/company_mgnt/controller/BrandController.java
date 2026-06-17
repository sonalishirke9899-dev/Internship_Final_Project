package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Brand;
import sbi.company_mgnt.serviceimple.*;

@RestController
@RequestMapping("/brand")
public class BrandController {

    @Autowired
    private CreateBrandServiceImple createBrandServiceImple;

    @Autowired
    private FetchAllBrandServiceImple fetchAllBrandServiceImple;

    @Autowired
    private FetchByIdBrandServiceImple fetchByIdBrandServiceImple;

    @Autowired
    private UpdateBrandServiceImple updateBrandServiceImple;

    @Autowired
    private DeleteBrandServiceImple deleteBrandServiceImple;
    

    public BrandController(CreateBrandServiceImple createBrandServiceImple,
			FetchAllBrandServiceImple fetchAllBrandServiceImple, FetchByIdBrandServiceImple fetchByIdBrandServiceImple,
			UpdateBrandServiceImple updateBrandServiceImple, DeleteBrandServiceImple deleteBrandServiceImple) {
		super();
		this.createBrandServiceImple = createBrandServiceImple;
		this.fetchAllBrandServiceImple = fetchAllBrandServiceImple;
		this.fetchByIdBrandServiceImple = fetchByIdBrandServiceImple;
		this.updateBrandServiceImple = updateBrandServiceImple;
		this.deleteBrandServiceImple = deleteBrandServiceImple;
	}

	public BrandController() {
		super();
		// TODO Auto-generated constructor stub
	}

	@GetMapping("/all")
    public ResponseEntity<List<Brand>> getAllBrands() {
        return new ResponseEntity<>(
                fetchAllBrandServiceImple.fetchAllBrands(),
                HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Brand> getBrandById(@PathVariable int id) {
        return new ResponseEntity<>(
                fetchByIdBrandServiceImple.fetchBrandById(id),
                HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<Brand> saveBrand(@RequestBody Brand brand) {
        return new ResponseEntity<>(
                createBrandServiceImple.addBrand(brand),
                HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Brand> updateBrand(
            @RequestBody Brand brand,
            @PathVariable int id) {

        return new ResponseEntity<>(
                updateBrandServiceImple.updateBrand(brand, id),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteBrand(@PathVariable int id) {
        deleteBrandServiceImple.deleteBrand(id);
    }
}