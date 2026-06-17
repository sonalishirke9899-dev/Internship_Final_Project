package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Address;
import sbi.company_mgnt.repository.AddressRepository;
import sbi.company_mgnt.service.CreateAddressService;

@Service
public class CreateAddressServiceImple
        implements CreateAddressService {

    @Autowired
    private AddressRepository addressRepository;

    public CreateAddressServiceImple() {
        super();
    }

    public CreateAddressServiceImple(
            AddressRepository addressRepository) {
        super();
        this.addressRepository = addressRepository;
    }

    @Override
    public Address addAddress(Address address) {
        return addressRepository.save(address);
    }
}