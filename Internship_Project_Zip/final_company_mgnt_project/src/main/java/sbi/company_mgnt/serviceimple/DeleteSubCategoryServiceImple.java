package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.SubCategoryRepository;
import sbi.company_mgnt.service.DeleteSubCategoryService;

@Service
public class DeleteSubCategoryServiceImple
        implements DeleteSubCategoryService {

    @Autowired
    private SubCategoryRepository subCategoryRepository;

    public DeleteSubCategoryServiceImple() {
        super();
    }

    public DeleteSubCategoryServiceImple(
            SubCategoryRepository subCategoryRepository) {
        super();
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public void deleteSubCategory(int id) {
        subCategoryRepository.deleteById(id);
    }
}