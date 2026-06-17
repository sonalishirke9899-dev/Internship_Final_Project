package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.UPI;
import sbi.company_mgnt.repository.UPIRepository;
import sbi.company_mgnt.service.UpdateUPIService;

@Service
public class UpdateUPIServiceImple implements UpdateUPIService {

    @Autowired
    private UPIRepository upiRepository;

    public UpdateUPIServiceImple() {
        super();
    }

    public UpdateUPIServiceImple(UPIRepository upiRepository) {
        super();
        this.upiRepository = upiRepository;
    }

    @Override
    public UPI updateUPI(UPI upi, int id) {

        UPI u1 = upiRepository.findById(id).get();

        u1.setAmount(upi.getAmount());
        u1.setUser(upi.getUser());

        return upiRepository.save(u1);
    }
}