package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CustomerQuery;
import sbi.company_mgnt.repository.CustomerQueryRepository;
import sbi.company_mgnt.service.FetchByIdCustomerQueryService;

@Service
public class FetchByIdCustomerQueryServiceImple implements FetchByIdCustomerQueryService {

	@Autowired
	private CustomerQueryRepository customerQueryRepository;

	@Override
	public CustomerQuery fetchCustomerQueryById(int id) {

		return customerQueryRepository.findById(id).get();

	}
}