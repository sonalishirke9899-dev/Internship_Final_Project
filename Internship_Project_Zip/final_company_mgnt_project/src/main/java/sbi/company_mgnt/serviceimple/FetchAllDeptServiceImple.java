package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Dept;
import sbi.company_mgnt.repository.DeptRepository;
import sbi.company_mgnt.service.FetchAllDeptService;

@Service
public class FetchAllDeptServiceImple implements FetchAllDeptService {

    @Autowired
    private DeptRepository deptRepository;
    

    public FetchAllDeptServiceImple(DeptRepository deptRepository) {
		super();
		this.deptRepository = deptRepository;
	}


	public FetchAllDeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Dept> fetchAllDept() {
        return deptRepository.findAll();
    }
}