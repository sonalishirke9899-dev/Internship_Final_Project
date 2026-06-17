package sbi.company_mgnt.service;

import java.util.List;

import sbi.company_mgnt.entity.Invoice;

public interface FetchAllInvoiceService {

    List<Invoice> fetchAllInvoices();

}