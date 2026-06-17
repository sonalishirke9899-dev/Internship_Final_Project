package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Company;
import sbi.company_mgnt.repository.CompanyRepository;
import sbi.company_mgnt.service.FetchByIdCompanyService;

@Service
public class FetchByIdCompanyServiceImple implements FetchByIdCompanyService {

    @Autowired
    private CompanyRepository companyRepository;
    

    public FetchByIdCompanyServiceImple(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}


	public FetchByIdCompanyServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Company fetchCompanyById(int id) {
        return companyRepository.findById(id).get();
    }
}