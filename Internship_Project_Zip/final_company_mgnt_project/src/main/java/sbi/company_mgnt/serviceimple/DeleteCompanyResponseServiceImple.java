package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CompanyResponseRepository;
import sbi.company_mgnt.service.DeleteCompanyResponseService;

@Service
public class DeleteCompanyResponseServiceImple implements DeleteCompanyResponseService {

	@Autowired
	private CompanyResponseRepository companyResponseRepository;

	@Override
	public void deleteCompanyResponse(int id) {

		companyResponseRepository.deleteById(id);

	}
}