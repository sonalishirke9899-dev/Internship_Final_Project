package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.CustomerQuery;
import sbi.company_mgnt.repository.CustomerQueryRepository;
import sbi.company_mgnt.service.UpdateCustomerQueryService;

@Service
public class UpdateCustomerQueryServiceImple implements UpdateCustomerQueryService {

	@Autowired
	private CustomerQueryRepository customerQueryRepository;

	@Override
	public CustomerQuery updateCustomerQuery(CustomerQuery customerQuery, int id) {

		CustomerQuery cq = customerQueryRepository.findById(id).get();

		cq.setShippingDetails(customerQuery.getShippingDetails());
		cq.setInvoice(customerQuery.getInvoice());

		return customerQueryRepository.save(cq);
	}
}