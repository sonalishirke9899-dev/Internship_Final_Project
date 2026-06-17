package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Brand;

public interface FetchByIdBrandService {
    Brand fetchBrandById(int id);
}