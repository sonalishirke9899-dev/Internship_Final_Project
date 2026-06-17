package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Owner;
import sbi.company_mgnt.repository.OwnerRepository;
import sbi.company_mgnt.service.FetchAllOwnerService;

@Service
public class FetchAllOwnerServiceImple implements FetchAllOwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public FetchAllOwnerServiceImple() {
        super();
    }

    public FetchAllOwnerServiceImple(OwnerRepository ownerRepository) {
        super();
        this.ownerRepository = ownerRepository;
    }

    @Override
    public List<Owner> fetchAllOwners() {
        return ownerRepository.findAll();
    }
}