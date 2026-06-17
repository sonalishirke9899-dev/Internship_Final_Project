package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Product;

public interface UpdateProductService {
    Product updateProduct(Product product, int id);
}