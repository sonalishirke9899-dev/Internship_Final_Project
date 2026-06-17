package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.PaymentMode;
import sbi.company_mgnt.repository.PaymentModeRepository;
import sbi.company_mgnt.service.CreatePaymentModeService;

@Service
public class CreatePaymentModeServiceImple
        implements CreatePaymentModeService {

    @Autowired
    private PaymentModeRepository paymentModeRepository;

    public CreatePaymentModeServiceImple() {
        super();
    }

    public CreatePaymentModeServiceImple(
            PaymentModeRepository paymentModeRepository) {
        super();
        this.paymentModeRepository = paymentModeRepository;
    }

    @Override
    public PaymentMode addPaymentMode(
            PaymentMode paymentMode) {

        return paymentModeRepository.save(paymentMode);
    }
}