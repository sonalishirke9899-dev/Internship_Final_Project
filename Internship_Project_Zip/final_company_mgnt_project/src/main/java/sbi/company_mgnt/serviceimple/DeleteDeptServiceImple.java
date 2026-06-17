package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.DeptRepository;
import sbi.company_mgnt.service.DeleteDeptService;

@Service
public class DeleteDeptServiceImple implements DeleteDeptService {

    @Autowired
    private DeptRepository deptRepository;
    

    public DeleteDeptServiceImple(DeptRepository deptRepository) {
		super();
		this.deptRepository = deptRepository;
	}


	public DeleteDeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteDept(int id) {
        deptRepository.deleteById(id);
    }
}