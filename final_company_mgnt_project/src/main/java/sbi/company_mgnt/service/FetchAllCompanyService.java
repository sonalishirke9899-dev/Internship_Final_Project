package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Company;

public interface FetchAllCompanyService {
    List<Company> fetchAllCompanies();
}