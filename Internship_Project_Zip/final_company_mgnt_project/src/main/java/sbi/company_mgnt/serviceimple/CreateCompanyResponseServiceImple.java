package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CompanyResponse;
import sbi.company_mgnt.repository.CompanyResponseRepository;
import sbi.company_mgnt.service.CreateCompanyResponseService;

@Service
public class CreateCompanyResponseServiceImple implements CreateCompanyResponseService {

	@Autowired
	private CompanyResponseRepository companyResponseRepository;

	@Override
	public CompanyResponse addCompanyResponse(CompanyResponse companyResponse) {

		return companyResponseRepository.save(companyResponse);

	}
}