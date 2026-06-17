package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.AddressRepository;
import sbi.company_mgnt.service.DeleteAddressService;

@Service
public class DeleteAddressServiceImple
        implements DeleteAddressService {

    @Autowired
    private AddressRepository addressRepository;

    public DeleteAddressServiceImple() {
        super();
    }

    public DeleteAddressServiceImple(
            AddressRepository addressRepository) {
        super();
        this.addressRepository = addressRepository;
    }

    @Override
    public void deleteAddress(int id) {
        addressRepository.deleteById(id);
    }
}