package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Manager;
import sbi.company_mgnt.repository.ManagerRepository;
import sbi.company_mgnt.service.CreateManagerService;

@Service
public class CreateManagerServiceImple implements CreateManagerService {

    @Autowired
    private ManagerRepository managerRepository;
    

    public CreateManagerServiceImple(ManagerRepository managerRepository) {
		super();
		this.managerRepository = managerRepository;
	}


	public CreateManagerServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public Manager addManager(Manager manager) {
		return managerRepository.save(manager);
	}


	
}