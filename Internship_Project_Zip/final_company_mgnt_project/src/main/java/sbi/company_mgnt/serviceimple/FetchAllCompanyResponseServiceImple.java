package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CompanyResponse;
import sbi.company_mgnt.repository.CompanyResponseRepository;
import sbi.company_mgnt.service.FetchAllCompanyResponseService;

@Service
public class FetchAllCompanyResponseServiceImple implements FetchAllCompanyResponseService {

	@Autowired
	private CompanyResponseRepository companyResponseRepository;

	@Override
	public List<CompanyResponse> fetchAllCompanyResponses() {

		return companyResponseRepository.findAll();

	}
}