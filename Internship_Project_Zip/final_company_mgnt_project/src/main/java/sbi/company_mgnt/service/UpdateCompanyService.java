package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Company;

public interface UpdateCompanyService {
    Company updateCompany(Company company, int id);
}