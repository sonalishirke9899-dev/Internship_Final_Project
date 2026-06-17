package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.CustomerQuery;

public interface FetchAllCustomerQueryService {

	List<CustomerQuery> fetchAllCustomerQueries();

}