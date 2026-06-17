package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CompanyResponse;
import sbi.company_mgnt.repository.CompanyResponseRepository;
import sbi.company_mgnt.service.UpdateCompanyResponseService;

@Service
public class UpdateCompanyResponseServiceImple implements UpdateCompanyResponseService {

	@Autowired
	private CompanyResponseRepository companyResponseRepository;

	@Override
	public CompanyResponse updateCompanyResponse(CompanyResponse companyResponse, int id) {

		CompanyResponse cr = companyResponseRepository.findById(id).get();

		cr.setcQuery(companyResponse.getcQuery());
		cr.setMsg(companyResponse.getMsg());

		return companyResponseRepository.save(cr);
	}
}