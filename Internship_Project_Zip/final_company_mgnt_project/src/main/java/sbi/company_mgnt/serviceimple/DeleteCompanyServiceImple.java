package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CompanyRepository;
import sbi.company_mgnt.service.DeleteCompanyService;

@Service
public class DeleteCompanyServiceImple implements DeleteCompanyService {

    @Autowired
    private CompanyRepository companyRepository;
    

    public DeleteCompanyServiceImple(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}


	public DeleteCompanyServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteCompany(int id) {
        companyRepository.deleteById(id);
    }
}