package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;

import sbi.company_mgnt.entity.Dept;
import sbi.company_mgnt.repository.DeptRepository;
import sbi.company_mgnt.service.CreateDeptService;

public class CreateDeptServiceImple implements CreateDeptService {
	  @Autowired
	    private DeptRepository deptRepository;

	    public CreateDeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}
		public CreateDeptServiceImple(DeptRepository deptRepository) {
			super();
			this.deptRepository = deptRepository;
		}


		@Override
	    public Dept addDept(Dept dept) {
	        return deptRepository.save(dept);
	    }

}
