package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.ShippingDetails;
import sbi.company_mgnt.repository.ShippingDetailsRepository;
import sbi.company_mgnt.service.UpdateShippingDetailsService;

@Service
public class UpdateShippingDetailsServiceImple implements UpdateShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    public UpdateShippingDetailsServiceImple() {
        super();
    }

    public UpdateShippingDetailsServiceImple(ShippingDetailsRepository shippingDetailsRepository) {
        super();
        this.shippingDetailsRepository = shippingDetailsRepository;
    }

    @Override
    public ShippingDetails updateShippingDetails(ShippingDetails shippingDetails, int id) {

        ShippingDetails s1 = shippingDetailsRepository.findById(id).get();

        s1.setUsers(shippingDetails.getUsers());

        return shippingDetailsRepository.save(s1);
    }
}