package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Category;

public interface FetchByIdCategoryService {

    Category fetchCategoryById(int id);

}