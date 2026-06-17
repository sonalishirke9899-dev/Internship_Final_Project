package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.CustomerQuery;

public interface UpdateCustomerQueryService {

	CustomerQuery updateCustomerQuery(CustomerQuery customerQuery,int id);

}