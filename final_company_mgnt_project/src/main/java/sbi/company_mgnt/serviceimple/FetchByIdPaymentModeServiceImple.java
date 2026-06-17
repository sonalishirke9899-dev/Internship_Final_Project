package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.PaymentMode;
import sbi.company_mgnt.repository.PaymentModeRepository;
import sbi.company_mgnt.service.FetchByIdPaymentModeService;

@Service
public class FetchByIdPaymentModeServiceImple implements FetchByIdPaymentModeService {

    @Autowired
    private PaymentModeRepository paymentModeRepository;

    public FetchByIdPaymentModeServiceImple() {
        super();
    }

    public FetchByIdPaymentModeServiceImple(PaymentModeRepository paymentModeRepository) {
        super();
        this.paymentModeRepository = paymentModeRepository;
    }

    @Override
    public PaymentMode fetchPaymentModeById(int id) {
        return paymentModeRepository.findById(id).get();
    }
}