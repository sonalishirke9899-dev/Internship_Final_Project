package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Owner;
import sbi.company_mgnt.repository.OwnerRepository;
import sbi.company_mgnt.service.CreateOwnerService;

@Service
public class CreateOwnerServiceImple implements CreateOwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public CreateOwnerServiceImple() {
        super();
    }

    public CreateOwnerServiceImple(OwnerRepository ownerRepository) {
        super();
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Owner addOwner(Owner owner) {
        return ownerRepository.save(owner);
    }
}