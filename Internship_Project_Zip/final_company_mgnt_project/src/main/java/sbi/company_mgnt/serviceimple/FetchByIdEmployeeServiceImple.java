package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Employee;
import sbi.company_mgnt.repository.EmployeeRepository;
import sbi.company_mgnt.service.FetchByIdEmployeeService;

@Service
public class FetchByIdEmployeeServiceImple implements FetchByIdEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    

    public FetchByIdEmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}


	public FetchByIdEmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Employee fetchEmployeeById(int id) {
        return employeeRepository.findById(id).get();
    }
}