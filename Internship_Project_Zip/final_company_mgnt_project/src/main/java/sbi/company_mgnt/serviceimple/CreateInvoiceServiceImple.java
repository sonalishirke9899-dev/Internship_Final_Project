package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Invoice;
import sbi.company_mgnt.repository.InvoiceRepository;
import sbi.company_mgnt.service.CreateInvoiceService;

@Service
public class CreateInvoiceServiceImple implements CreateInvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public CreateInvoiceServiceImple() {
        super();
    }

    public CreateInvoiceServiceImple(InvoiceRepository invoiceRepository) {
        super();
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Invoice addInvoice(Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
}