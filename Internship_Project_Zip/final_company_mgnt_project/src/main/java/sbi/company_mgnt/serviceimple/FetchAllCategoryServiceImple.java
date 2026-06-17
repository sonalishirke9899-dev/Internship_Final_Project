package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.repository.CategoryRepository;
import sbi.company_mgnt.service.FetchAllCategoryService;

@Service
public class FetchAllCategoryServiceImple
        implements FetchAllCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public FetchAllCategoryServiceImple() {
        super();
    }

    public FetchAllCategoryServiceImple(
            CategoryRepository categoryRepository) {
        super();
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> fetchAllCategories() {
        return categoryRepository.findAll();
    }
}