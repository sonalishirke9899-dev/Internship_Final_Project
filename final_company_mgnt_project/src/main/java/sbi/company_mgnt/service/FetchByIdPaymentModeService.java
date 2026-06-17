package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.PaymentMode;

public interface FetchByIdPaymentModeService {

    PaymentMode fetchPaymentModeById(int id);

}