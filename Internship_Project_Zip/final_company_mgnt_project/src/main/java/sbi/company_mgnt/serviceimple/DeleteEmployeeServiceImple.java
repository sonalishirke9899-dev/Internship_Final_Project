package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.EmployeeRepository;
import sbi.company_mgnt.service.DeleteEmployeeService;

@Service
public class DeleteEmployeeServiceImple implements DeleteEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    

    public DeleteEmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}


	public DeleteEmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}