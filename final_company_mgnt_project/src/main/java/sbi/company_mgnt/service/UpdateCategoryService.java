package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Category;

public interface UpdateCategoryService {

    Category updateCategory(Category category, int id);

}