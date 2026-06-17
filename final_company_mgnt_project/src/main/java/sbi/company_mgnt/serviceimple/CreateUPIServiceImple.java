package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.UPI;
import sbi.company_mgnt.repository.UPIRepository;
import sbi.company_mgnt.service.CreateUPIService;

@Service
public class CreateUPIServiceImple implements CreateUPIService {

    @Autowired
    private UPIRepository upiRepository;

    public CreateUPIServiceImple() {
        super();
    }

    public CreateUPIServiceImple(UPIRepository upiRepository) {
        super();
        this.upiRepository = upiRepository;
    }

    @Override
    public UPI addUPI(UPI upi) {
        return upiRepository.save(upi);
    }
}