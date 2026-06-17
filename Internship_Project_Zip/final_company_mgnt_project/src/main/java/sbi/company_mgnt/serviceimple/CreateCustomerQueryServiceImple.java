package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CustomerQuery;
import sbi.company_mgnt.repository.CustomerQueryRepository;
import sbi.company_mgnt.service.CreateCustomerQueryService;

@Service
public class CreateCustomerQueryServiceImple implements CreateCustomerQueryService {

	@Autowired
	private CustomerQueryRepository customerQueryRepository;

	@Override
	public CustomerQuery addCustomerQuery(CustomerQuery customerQuery) {

		return customerQueryRepository.save(customerQuery);
	}
}