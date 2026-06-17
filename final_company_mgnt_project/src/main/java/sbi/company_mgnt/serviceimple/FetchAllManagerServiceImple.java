package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Manager;
import sbi.company_mgnt.repository.ManagerRepository;
import sbi.company_mgnt.service.FetchAllManagerService;

@Service
public class FetchAllManagerServiceImple implements FetchAllManagerService {

    @Autowired
    private ManagerRepository managerRepository;
    

    public FetchAllManagerServiceImple(ManagerRepository managerRepository) {
		super();
		this.managerRepository = managerRepository;
	}


	public FetchAllManagerServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Manager> fetchAllManagers() {
        return managerRepository.findAll();
    }
}