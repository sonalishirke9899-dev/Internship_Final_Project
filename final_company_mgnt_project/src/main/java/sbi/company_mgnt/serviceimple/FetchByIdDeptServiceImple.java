package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Dept;
import sbi.company_mgnt.repository.DeptRepository;
import sbi.company_mgnt.service.FetchByIdDeptService;

@Service
public class FetchByIdDeptServiceImple implements FetchByIdDeptService {

    @Autowired
    private DeptRepository deptRepository;
    

    public FetchByIdDeptServiceImple(DeptRepository deptRepository) {
		super();
		this.deptRepository = deptRepository;
	}


	public FetchByIdDeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Dept fetchDeptById(int id) {
        return deptRepository.findById(id).get();
    }
}