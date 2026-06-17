package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Invoice;

public interface FetchByIdInvoiceService {

    Invoice fetchInvoiceById(int id);

}