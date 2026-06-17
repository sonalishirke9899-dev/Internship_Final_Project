package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Owner;
import sbi.company_mgnt.repository.OwnerRepository;
import sbi.company_mgnt.service.FetchByIdOwnerService;

@Service
public class FetchByIdOwnerServiceImple implements FetchByIdOwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public FetchByIdOwnerServiceImple() {
        super();
    }

    public FetchByIdOwnerServiceImple(OwnerRepository ownerRepository) {
        super();
        this.ownerRepository = ownerRepository;
    }

    @Override
    public Owner fetchOwnerById(int id) {
        return ownerRepository.findById(id).get();
    }
}