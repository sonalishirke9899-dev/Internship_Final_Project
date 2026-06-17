package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CustomerQuery;
import sbi.company_mgnt.repository.CustomerQueryRepository;
import sbi.company_mgnt.service.FetchAllCustomerQueryService;

@Service
public class FetchAllCustomerQueryServiceImple implements FetchAllCustomerQueryService {

	@Autowired
	private CustomerQueryRepository customerQueryRepository;

	@Override
	public List<CustomerQuery> fetchAllCustomerQueries() {

		return customerQueryRepository.findAll();
	}
}