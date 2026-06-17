package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.PaymentMode;

public interface UpdatePaymentModeService {

    PaymentMode updatePaymentMode(
            PaymentMode paymentMode,
            int id);

}