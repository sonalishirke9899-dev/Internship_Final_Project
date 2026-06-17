package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CustomerQueryRepository;
import sbi.company_mgnt.service.DeleteCustomerQueryService;

@Service
public class DeleteCustomerQueryServiceImple implements DeleteCustomerQueryService {

	@Autowired
	private CustomerQueryRepository customerQueryRepository;

	@Override
	public void deleteCustomerQuery(int id) {

		customerQueryRepository.deleteById(id);

	}
}