package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.ManagerRepository;
import sbi.company_mgnt.service.DeleteManagerService;

@Service
public class DeleteManagerServiceImple implements DeleteManagerService {

    @Autowired
    private ManagerRepository managerRepository;
    

    public DeleteManagerServiceImple(ManagerRepository managerRepository) {
		super();
		this.managerRepository = managerRepository;
	}


	public DeleteManagerServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteManager(int id) {
        managerRepository.deleteById(id);
    }
}