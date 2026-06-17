package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Dept;
import sbi.company_mgnt.repository.DeptRepository;
import sbi.company_mgnt.service.UpdateDeptService;

@Service
public class UpdateDeptServiceImple implements UpdateDeptService {

    @Autowired
    private DeptRepository deptRepository;
    

    public UpdateDeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	public UpdateDeptServiceImple(DeptRepository deptRepository) {
		super();
		this.deptRepository = deptRepository;
	}


	@Override
    public Dept updateDept(Dept dept, int id) {

        Dept d1 = deptRepository.findById(id).get();

        d1.setName(dept.getName());
        d1.setManager(dept.getManager());
        d1.setEmployees(dept.getEmployees());
        d1.setAdmin(dept.getAdmin());

        return deptRepository.save(d1);
    }
}