package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.repository.SubCategoryRepository;
import sbi.company_mgnt.service.UpdateSubCategoryService;

@Service
public class UpdateSubCategoryServiceImple
        implements UpdateSubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public UpdateSubCategoryServiceImple() {
        super();
    }

    public UpdateSubCategoryServiceImple(
            SubCategoryRepository subCategoryRepository) {
        super();
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public SubCategory updateSubCategory(
            SubCategory subCategory, int id) {

        SubCategory s1 =
                subCategoryRepository.findById(id).get();

        s1.setName(subCategory.getName());
        s1.setProducts(subCategory.getProducts());
        s1.setBrands(subCategory.getBrands());

        return subCategoryRepository.save(s1);
    }
}