package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.ShippingDetailsRepository;
import sbi.company_mgnt.service.DeleteShippingDetailsService;

@Service
public class DeleteShippingDetailsServiceImple implements DeleteShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    @Override
    public void deleteShippingDetails(int id) {

        shippingDetailsRepository.deleteById(id);

    }
}