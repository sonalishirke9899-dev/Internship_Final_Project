package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Address;
import sbi.company_mgnt.repository.AddressRepository;
import sbi.company_mgnt.service.FetchAllAddressService;

@Service
public class FetchAllAddressServiceImple
        implements FetchAllAddressService {

    @Autowired
    private AddressRepository addressRepository;

    public FetchAllAddressServiceImple() {
        super();
    }

    public FetchAllAddressServiceImple(
            AddressRepository addressRepository) {
        super();
        this.addressRepository = addressRepository;
    }

    @Override
    public List<Address> fetchAllAddresses() {
        return addressRepository.findAll();
    }
}