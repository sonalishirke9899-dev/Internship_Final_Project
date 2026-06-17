package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Employee;

public interface FetchByIdEmployeeService {
    Employee fetchEmployeeById(int id);
}