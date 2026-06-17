package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Company;
import sbi.company_mgnt.repository.CompanyRepository;
import sbi.company_mgnt.service.CreateCompanyService;

@Service
public class CreateCompanyServiceImple implements CreateCompanyService {

    @Autowired
    private CompanyRepository companyRepository;
    

    public CreateCompanyServiceImple(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}


	public CreateCompanyServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Company addCompany(Company company) {
        return companyRepository.save(company);
    }
}