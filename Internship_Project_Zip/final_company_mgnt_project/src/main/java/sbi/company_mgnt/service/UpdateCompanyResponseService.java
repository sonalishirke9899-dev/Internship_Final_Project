package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.CompanyResponse;

public interface UpdateCompanyResponseService {

	CompanyResponse updateCompanyResponse(CompanyResponse companyResponse, int id);

}