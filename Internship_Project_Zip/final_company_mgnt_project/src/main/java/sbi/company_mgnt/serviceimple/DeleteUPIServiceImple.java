package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.UPIRepository;
import sbi.company_mgnt.service.DeleteUPIService;

@Service
public class DeleteUPIServiceImple implements DeleteUPIService {

    @Autowired
    private UPIRepository upiRepository;

    @Override
    public void deleteUPI(int id) {
        upiRepository.deleteById(id);
    }
}