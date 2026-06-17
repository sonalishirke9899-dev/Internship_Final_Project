package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Employee;

public interface FetchAllEmployeeService {
    List<Employee> fetchAllEmployees();
}