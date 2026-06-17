package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Employee;
import sbi.company_mgnt.repository.EmployeeRepository;
import sbi.company_mgnt.service.FetchAllEmployeeService;

@Service
public class FetchAllEmployeeServiceImple implements FetchAllEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    

    public FetchAllEmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}


	public FetchAllEmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Employee> fetchAllEmployees() {
        return employeeRepository.findAll();
    }
}