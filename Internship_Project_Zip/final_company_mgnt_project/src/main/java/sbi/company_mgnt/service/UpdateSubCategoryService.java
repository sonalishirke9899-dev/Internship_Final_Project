package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.SubCategory;

public interface UpdateSubCategoryService {

    SubCategory updateSubCategory(
            SubCategory subCategory, int id);

}