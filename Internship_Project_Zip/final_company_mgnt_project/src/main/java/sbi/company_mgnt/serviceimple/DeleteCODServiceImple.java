package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CODRepository;
import sbi.company_mgnt.service.DeleteCODService;

@Service
public class DeleteCODServiceImple implements DeleteCODService {

    @Autowired
    private CODRepository codRepository;

    @Override
    public void deleteCOD(int id) {

        codRepository.deleteById(id);
    }
}