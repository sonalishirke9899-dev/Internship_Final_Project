package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.PaymentMode;

public interface FetchAllPaymentModeService {

    List<PaymentMode> fetchAllPaymentModes();

}