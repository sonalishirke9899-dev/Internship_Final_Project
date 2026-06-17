package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.COD;
import sbi.company_mgnt.repository.CODRepository;
import sbi.company_mgnt.service.CreateCODService;

@Service
public class CreateCODServiceImple implements CreateCODService {

    @Autowired
    private CODRepository codRepository;

    public CreateCODServiceImple() {
        super();
    }

    public CreateCODServiceImple(CODRepository codRepository) {
        super();
        this.codRepository = codRepository;
    }

    @Override
    public COD addCOD(COD cod) {
        return codRepository.save(cod);
    }
}