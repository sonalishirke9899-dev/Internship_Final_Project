package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.repository.CategoryRepository;
import sbi.company_mgnt.service.FetchByIdCategoryService;

@Service
public class FetchByIdCategoryServiceImple
        implements FetchByIdCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public FetchByIdCategoryServiceImple() {
        super();
    }

    public FetchByIdCategoryServiceImple(
            CategoryRepository categoryRepository) {
        super();
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category fetchCategoryById(int id) {
        return categoryRepository.findById(id).get();
    }
}