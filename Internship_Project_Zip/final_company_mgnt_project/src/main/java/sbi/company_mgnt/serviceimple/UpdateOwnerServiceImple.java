package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Owner;
import sbi.company_mgnt.repository.OwnerRepository;
import sbi.company_mgnt.service.UpdateOwnerService;

@Service
public class UpdateOwnerServiceImple implements UpdateOwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public UpdateOwnerServiceImple() {
        super();
    }

    public UpdateOwnerServiceImple(OwnerRepository ownerRepository) {
        super();
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Owner updateOwner(Owner owner, int id) {

        Owner o1 = ownerRepository.findById(id).get();

        o1.setName(owner.getName());
        o1.setAdhar(owner.getAdhar());
        o1.setPanNo(owner.getPanNo());
        o1.setMailId(owner.getMailId());
        o1.setIncome(owner.getIncome());
        o1.setExperience(owner.getExperience());
        o1.setDob(owner.getDob());
        o1.setMobileNo(owner.getMobileNo());
        o1.setAddresses(owner.getAddresses());
        o1.setCompany(owner.getCompany());
        o1.setManagers(owner.getManagers());

        return ownerRepository.save(o1);
    }
}