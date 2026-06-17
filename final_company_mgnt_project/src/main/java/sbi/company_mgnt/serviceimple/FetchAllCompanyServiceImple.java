package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Company;
import sbi.company_mgnt.repository.CompanyRepository;
import sbi.company_mgnt.service.FetchAllCompanyService;

@Service
public class FetchAllCompanyServiceImple implements FetchAllCompanyService {

    @Autowired
    private CompanyRepository companyRepository;
    

    public FetchAllCompanyServiceImple(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}


	public FetchAllCompanyServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Company> fetchAllCompanies() {
        return companyRepository.findAll();
    }
}