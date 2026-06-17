package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Company;
import sbi.company_mgnt.repository.CompanyRepository;
import sbi.company_mgnt.service.UpdateCompanyService;

@Service
public class UpdateCompanyServiceImple implements UpdateCompanyService {

    @Autowired
    private CompanyRepository companyRepository;
    

    public UpdateCompanyServiceImple(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}


	public UpdateCompanyServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Company updateCompany(Company company, int id) {

        Company c1 = companyRepository.findById(id).get();

        c1.setName(company.getName());
        c1.setAddresses(company.getAddresses());
        c1.setOwner(company.getOwner());
        c1.setManagers(company.getManagers());
        c1.setAdmins(company.getAdmins());
        c1.setEmployees(company.getEmployees());
        c1.setDepts(company.getDepts());
        c1.setTypes(company.getTypes());

        return companyRepository.save(c1);
    }
}