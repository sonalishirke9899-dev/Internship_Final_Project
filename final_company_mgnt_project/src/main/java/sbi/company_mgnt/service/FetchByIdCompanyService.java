package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Company;

public interface FetchByIdCompanyService {
    Company fetchCompanyById(int id);
}