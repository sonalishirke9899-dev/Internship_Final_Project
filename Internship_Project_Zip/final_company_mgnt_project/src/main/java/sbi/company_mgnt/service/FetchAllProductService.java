package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Product;

public interface FetchAllProductService {
    List<Product> fetchAllProducts();
}