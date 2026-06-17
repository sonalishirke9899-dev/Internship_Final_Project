package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CompanyResponse;
import sbi.company_mgnt.repository.CompanyResponseRepository;
import sbi.company_mgnt.service.FetchByIdCompanyResponseService;

@Service
public class FetchByIdCompanyResponseServiceImple implements FetchByIdCompanyResponseService {

	@Autowired
	private CompanyResponseRepository companyResponseRepository;

	@Override
	public CompanyResponse fetchCompanyResponseById(int id) {

		return companyResponseRepository.findById(id).get();

	}
}