package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.InvoiceRepository;
import sbi.company_mgnt.service.DeleteInvoiceService;

@Service
public class DeleteInvoiceServiceImple implements DeleteInvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    public void deleteInvoice(int id) {

        invoiceRepository.deleteById(id);

    }
}