package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Employee;

public interface UpdateEmployeeService {
    Employee updateEmployee(Employee employee, int id);
}