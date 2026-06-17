package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Category;

public interface FetchAllCategoryService {

    List<Category> fetchAllCategories();

}