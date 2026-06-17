package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.PaymentModeRepository;
import sbi.company_mgnt.service.DeletePaymentModeService;

@Service
public class DeletePaymentModeServiceImple implements DeletePaymentModeService {

    @Autowired
    private PaymentModeRepository paymentModeRepository;

    public DeletePaymentModeServiceImple() {
        super();
    }

    public DeletePaymentModeServiceImple(PaymentModeRepository paymentModeRepository) {
        super();
        this.paymentModeRepository = paymentModeRepository;
    }

    @Override
    public void deletePaymentMode(int id) {
        paymentModeRepository.deleteById(id);
    }
}