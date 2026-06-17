package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Category;
import sbi.company_mgnt.repository.CategoryRepository;
import sbi.company_mgnt.service.UpdateCategoryService;

@Service
public class UpdateCategoryServiceImple
        implements UpdateCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public UpdateCategoryServiceImple() {
        super();
    }

    public UpdateCategoryServiceImple(
            CategoryRepository categoryRepository) {
        super();
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category updateCategory(
            Category category, int id) {

        Category c1 =
                categoryRepository.findById(id).get();

        c1.setName(category.getName());
        c1.setSubCategories(
                category.getSubCategories());
        c1.setProducts(
                category.getProducts());
        c1.setBrands(
                category.getBrands());

        return categoryRepository.save(c1);
    }
}