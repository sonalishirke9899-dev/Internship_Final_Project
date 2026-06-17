package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Address;
import sbi.company_mgnt.repository.AddressRepository;
import sbi.company_mgnt.service.UpdateAddressService;

@Service
public class UpdateAddressServiceImple
        implements UpdateAddressService {

    @Autowired
    private AddressRepository addressRepository;

    public UpdateAddressServiceImple() {
        super();
    }

    public UpdateAddressServiceImple(
            AddressRepository addressRepository) {
        super();
        this.addressRepository = addressRepository;
    }

    @Override
    public Address updateAddress(
            Address address, int id) {

        Address a1 =
                addressRepository.findById(id).get();

        a1.setFlatNo(address.getFlatNo());
        a1.setArea(address.getArea());
        a1.setTown(address.getTown());
        a1.setCity(address.getCity());
        a1.setPincode(address.getPincode());
        a1.setTaluka(address.getTaluka());
        a1.setDistrict(address.getDistrict());
        a1.setState(address.getState());
        a1.setCountry(address.getCountry());

        return addressRepository.save(a1);
    }
}