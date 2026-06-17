package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.OwnerRepository;
import sbi.company_mgnt.service.DeleteOwnerService;

@Service
public class DeleteOwnerServiceImple implements DeleteOwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public DeleteOwnerServiceImple() {
        super();
    }

    public DeleteOwnerServiceImple(OwnerRepository ownerRepository) {
        super();
        this.ownerRepository = ownerRepository;
    }

    @Override
    public void deleteOwner(int id) {
        ownerRepository.deleteById(id);
    }
}