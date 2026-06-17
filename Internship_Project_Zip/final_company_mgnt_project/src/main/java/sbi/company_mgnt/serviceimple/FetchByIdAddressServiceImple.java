package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Address;
import sbi.company_mgnt.repository.AddressRepository;
import sbi.company_mgnt.service.FetchByIdAddressService;

@Service
public class FetchByIdAddressServiceImple
        implements FetchByIdAddressService {

    @Autowired
    private AddressRepository addressRepository;

    public FetchByIdAddressServiceImple() {
        super();
    }

    public FetchByIdAddressServiceImple(
            AddressRepository addressRepository) {
        super();
        this.addressRepository = addressRepository;
    }

    @Override
    public Address fetchAddressById(int id) {
        return addressRepository.findById(id).get();
    }
}