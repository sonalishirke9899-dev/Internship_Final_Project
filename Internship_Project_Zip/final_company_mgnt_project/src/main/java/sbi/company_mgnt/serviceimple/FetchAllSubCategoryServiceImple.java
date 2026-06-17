package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.SubCategory;
import sbi.company_mgnt.repository.SubCategoryRepository;
import sbi.company_mgnt.service.FetchAllSubCategoryService;

@Service
public class FetchAllSubCategoryServiceImple
        implements FetchAllSubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public FetchAllSubCategoryServiceImple() {
        super();
    }

    public FetchAllSubCategoryServiceImple(
            SubCategoryRepository subCategoryRepository) {
        super();
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public List<SubCategory> fetchAllSubCategories() {
        return subCategoryRepository.findAll();
    }
}