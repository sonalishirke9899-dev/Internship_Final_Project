package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CategoryRepository;
import sbi.company_mgnt.service.DeleteCategoryService;

@Service
public class DeleteCategoryServiceImple
        implements DeleteCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public DeleteCategoryServiceImple() {
        super();
    }

    public DeleteCategoryServiceImple(
            CategoryRepository categoryRepository) {
        super();
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void deleteCategory(int id) {
        categoryRepository.deleteById(id);
    }
}