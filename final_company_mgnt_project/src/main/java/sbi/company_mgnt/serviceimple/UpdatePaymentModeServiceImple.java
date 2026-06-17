package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.PaymentMode;
import sbi.company_mgnt.repository.PaymentModeRepository;
import sbi.company_mgnt.service.UpdatePaymentModeService;

@Service
public class UpdatePaymentModeServiceImple implements UpdatePaymentModeService {

    @Autowired
    private PaymentModeRepository paymentModeRepository;

    public UpdatePaymentModeServiceImple() {
        super();
    }

    public UpdatePaymentModeServiceImple(PaymentModeRepository paymentModeRepository) {
        super();
        this.paymentModeRepository = paymentModeRepository;
    }

    @Override
    public PaymentMode updatePaymentMode(PaymentMode paymentMode, int id) {

        PaymentMode pm = paymentModeRepository.findById(id).get();

        pm.setCod(paymentMode.getCod());
        pm.setUpi(paymentMode.getUpi());
        pm.setCard(paymentMode.getCard());
        pm.setDateofpayment(paymentMode.getDateofpayment());
        pm.setStatus(paymentMode.isStatus());

        return paymentModeRepository.save(pm);
    }
}