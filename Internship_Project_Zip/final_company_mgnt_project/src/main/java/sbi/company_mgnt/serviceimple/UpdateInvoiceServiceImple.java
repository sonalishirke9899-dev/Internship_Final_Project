package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Invoice;
import sbi.company_mgnt.repository.InvoiceRepository;
import sbi.company_mgnt.service.UpdateInvoiceService;

@Service
public class UpdateInvoiceServiceImple implements UpdateInvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    public UpdateInvoiceServiceImple() {
        super();
    }

    public UpdateInvoiceServiceImple(InvoiceRepository invoiceRepository) {
        super();
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public Invoice updateInvoice(Invoice invoice, int id) {

        Invoice i1 = invoiceRepository.findById(id).get();

        i1.setProducts(invoice.getProducts());
        i1.setPaymentMode(invoice.getPaymentMode());
        i1.setShippingDetails(invoice.getShippingDetails());
        i1.setTracking(invoice.getTracking());

        return invoiceRepository.save(i1);
    }
}