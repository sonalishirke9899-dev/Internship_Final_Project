package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Manager;
import sbi.company_mgnt.repository.ManagerRepository;
import sbi.company_mgnt.service.FetchByIdManagerService;

@Service
public class FetchByIdManagerServiceImple implements FetchByIdManagerService {

    @Autowired
    private ManagerRepository managerRepository;
    
    

    public FetchByIdManagerServiceImple(ManagerRepository managerRepository) {
		super();
		this.managerRepository = managerRepository;
	}



	public FetchByIdManagerServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}



	@Override
    public Manager fetchManagerById(int id) {
        return managerRepository.findById(id).get();
    }
}