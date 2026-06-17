package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.repository.SubCategoryRepository;
import sbi.company_mgnt.service.CreateSubCategoryService;

@Service
public class CreateSubCategoryServiceImple
        implements CreateSubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public CreateSubCategoryServiceImple() {
        super();
    }

    public CreateSubCategoryServiceImple(
            SubCategoryRepository subCategoryRepository) {
        super();
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public SubCategory addSubCategory(
            SubCategory subCategory) {

        return subCategoryRepository.save(subCategory);
    }
}