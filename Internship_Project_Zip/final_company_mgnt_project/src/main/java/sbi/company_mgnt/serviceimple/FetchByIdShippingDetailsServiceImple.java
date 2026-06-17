package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ShippingDetails;
import sbi.company_mgnt.repository.ShippingDetailsRepository;
import sbi.company_mgnt.service.FetchByIdShippingDetailsService;

@Service
public class FetchByIdShippingDetailsServiceImple implements FetchByIdShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    @Override
    public ShippingDetails fetchShippingDetailsById(int id) {

        return shippingDetailsRepository.findById(id).get();

    }
}