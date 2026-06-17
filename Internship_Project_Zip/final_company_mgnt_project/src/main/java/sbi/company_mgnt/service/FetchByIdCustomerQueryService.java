package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.CustomerQuery;

public interface FetchByIdCustomerQueryService {

	CustomerQuery fetchCustomerQueryById(int id);

}