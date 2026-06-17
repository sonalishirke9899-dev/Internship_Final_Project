package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ShippingDetails;
import sbi.company_mgnt.repository.ShippingDetailsRepository;
import sbi.company_mgnt.service.CreateShippingDetailsService;

@Service
public class CreateShippingDetailsServiceImple implements CreateShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    public CreateShippingDetailsServiceImple() {
        super();
    }

    public CreateShippingDetailsServiceImple(ShippingDetailsRepository shippingDetailsRepository) {
        super();
        this.shippingDetailsRepository = shippingDetailsRepository;
    }

    @Override
    public ShippingDetails addShippingDetails(ShippingDetails shippingDetails) {
        return shippingDetailsRepository.save(shippingDetails);
    }
}