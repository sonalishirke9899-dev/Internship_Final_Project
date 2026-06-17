package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Brand;

public interface UpdateBrandService {
    Brand updateBrand(Brand brand, int id);
}