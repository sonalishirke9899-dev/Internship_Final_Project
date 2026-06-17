package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Invoice;

public interface UpdateInvoiceService {

    Invoice updateInvoice(Invoice invoice, int id);

}
