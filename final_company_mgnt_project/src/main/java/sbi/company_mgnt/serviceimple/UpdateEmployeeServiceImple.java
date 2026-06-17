package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Employee;
import sbi.company_mgnt.repository.EmployeeRepository;
import sbi.company_mgnt.service.UpdateEmployeeService;

@Service
public class UpdateEmployeeServiceImple implements UpdateEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public UpdateEmployeeServiceImple(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}


	public UpdateEmployeeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Employee updateEmployee(Employee employee, int id) {

        Employee e1 = employeeRepository.findById(id).get();

        e1.setName(employee.getName());
        e1.setAdhar(employee.getAdhar());
        e1.setPanNo(employee.getPanNo());
        e1.setMailId(employee.getMailId());
        e1.setDoj(employee.getDoj());
        e1.setDob(employee.getDob());
        e1.setExperience(employee.getExperience());
        e1.setMobileNo(employee.getMobileNo());
        e1.setAddresses(employee.getAddresses());
        e1.setCompany(employee.getCompany());
        e1.setManager(employee.getManager());
        e1.setDept(employee.getDept());

        return employeeRepository.save(e1);
    }
}