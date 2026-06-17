package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.repository.SubCategoryRepository;
import sbi.company_mgnt.service.FetchByIdSubCategoryService;

@Service
public class FetchByIdSubCategoryServiceImple
        implements FetchByIdSubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public FetchByIdSubCategoryServiceImple() {
        super();
    }

    public FetchByIdSubCategoryServiceImple(
            SubCategoryRepository subCategoryRepository) {
        super();
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public SubCategory fetchSubCategoryById(int id) {
        return subCategoryRepository.findById(id).get();
    }
}