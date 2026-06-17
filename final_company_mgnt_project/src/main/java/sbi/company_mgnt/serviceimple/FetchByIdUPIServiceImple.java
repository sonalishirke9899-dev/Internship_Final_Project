package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.UPI;
import sbi.company_mgnt.repository.UPIRepository;
import sbi.company_mgnt.service.FetchByIdUPIService;

@Service
public class FetchByIdUPIServiceImple implements FetchByIdUPIService {

    @Autowired
    private UPIRepository upiRepository;

    public FetchByIdUPIServiceImple() {
        super();
    }

    public FetchByIdUPIServiceImple(UPIRepository upiRepository) {
        super();
        this.upiRepository = upiRepository;
    }

    @Override
    public UPI fetchUPIById(int id) {
        return upiRepository.findById(id).get();
    }
}