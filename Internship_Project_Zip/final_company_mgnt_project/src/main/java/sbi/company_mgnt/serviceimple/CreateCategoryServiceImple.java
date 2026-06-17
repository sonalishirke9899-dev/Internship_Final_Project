package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.repository.CategoryRepository;
import sbi.company_mgnt.service.CreateCategoryService;

@Service
public class CreateCategoryServiceImple
        implements CreateCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CreateCategoryServiceImple() {
        super();
    }

    public CreateCategoryServiceImple(
            CategoryRepository categoryRepository) {
        super();
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }
}