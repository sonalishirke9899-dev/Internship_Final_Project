package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Brand;

public interface FetchAllBrandService {
    List<Brand> fetchAllBrands();
}