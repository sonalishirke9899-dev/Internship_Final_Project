package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Manager;
import sbi.company_mgnt.repository.ManagerRepository;
import sbi.company_mgnt.service.UpdateManagerService;

@Service
public class UpdateManagerServiceImple implements UpdateManagerService {

    @Autowired
    private ManagerRepository managerRepository;
    

    public UpdateManagerServiceImple(ManagerRepository managerRepository) {
		super();
		this.managerRepository = managerRepository;
	}


	public UpdateManagerServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Manager updateManager(Manager manager, int id) {

        Manager m1 = managerRepository.findById(id).get();

        m1.setName(manager.getName());
        m1.setAdhar(manager.getAdhar());
        m1.setPanNo(manager.getPanNo());
        m1.setMailId(manager.getMailId());
        m1.setExperience(manager.getExperience());
        m1.setSalary(manager.getSalary());
        m1.setDob(manager.getDob());
        m1.setDoj(manager.getDoj());
        m1.setMobileNo(manager.getMobileNo());
        m1.setAddresses(manager.getAddresses());
        m1.setCompany(manager.getCompany());
        m1.setDept(manager.getDept());
        m1.setEmployees(manager.getEmployees());

        return managerRepository.save(m1);
    }
}