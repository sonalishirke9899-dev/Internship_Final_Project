package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.PaymentMode;
import sbi.company_mgnt.repository.PaymentModeRepository;
import sbi.company_mgnt.service.FetchAllPaymentModeService;

@Service
public class FetchAllPaymentModeServiceImple implements FetchAllPaymentModeService {

    @Autowired
    private PaymentModeRepository paymentModeRepository;

    public FetchAllPaymentModeServiceImple() {
        super();
    }

    public FetchAllPaymentModeServiceImple(PaymentModeRepository paymentModeRepository) {
        super();
        this.paymentModeRepository = paymentModeRepository;
    }

    @Override
    public List<PaymentMode> fetchAllPaymentModes() {
        return paymentModeRepository.findAll();
    }
}