package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ShippingDetails;
import sbi.company_mgnt.repository.ShippingDetailsRepository;
import sbi.company_mgnt.service.FetchAllShippingDetailsService;

@Service
public class FetchAllShippingDetailsServiceImple implements FetchAllShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    @Override
    public List<ShippingDetails> fetchAllShippingDetails() {

        return shippingDetailsRepository.findAll();

    }
}