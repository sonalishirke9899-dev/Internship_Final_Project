package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Invoice;
import sbi.company_mgnt.repository.InvoiceRepository;
import sbi.company_mgnt.service.FetchByIdInvoiceService;

@Service
public class FetchByIdInvoiceServiceImple implements FetchByIdInvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    public Invoice fetchInvoiceById(int id) {

        return invoiceRepository.findById(id).get();

    }
}