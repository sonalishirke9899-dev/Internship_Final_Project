package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Invoice;
import sbi.company_mgnt.repository.InvoiceRepository;
import sbi.company_mgnt.service.FetchAllInvoiceService;

@Service
public class FetchAllInvoiceServiceImple implements FetchAllInvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    public List<Invoice> fetchAllInvoices() {

        return invoiceRepository.findAll();

    }
}