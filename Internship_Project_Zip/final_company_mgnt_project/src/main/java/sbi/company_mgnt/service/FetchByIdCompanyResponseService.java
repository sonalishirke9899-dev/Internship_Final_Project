package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.CompanyResponse;

public interface FetchByIdCompanyResponseService {

	CompanyResponse fetchCompanyResponseById(int id);

}