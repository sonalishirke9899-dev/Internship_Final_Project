package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Employee;
import sbi.company_mgnt.repository.EmployeeRepository;
import sbi.company_mgnt.service.CreateEmployeeService;

@Service
public class CreateEmployeeServiceImple implements CreateEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    

    public CreateEmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}


	public CreateEmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
}