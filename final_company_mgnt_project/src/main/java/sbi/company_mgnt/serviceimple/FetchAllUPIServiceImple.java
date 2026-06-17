package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.UPI;
import sbi.company_mgnt.repository.UPIRepository;
import sbi.company_mgnt.service.FetchAllUPIService;

@Service
public class FetchAllUPIServiceImple implements FetchAllUPIService {

    @Autowired
    private UPIRepository upiRepository;

    public FetchAllUPIServiceImple() {
        super();
    }

    public FetchAllUPIServiceImple(UPIRepository upiRepository) {
        super();
        this.upiRepository = upiRepository;
    }

    @Override
    public List<UPI> fetchAllUPIs() {
        return upiRepository.findAll();
    }
}