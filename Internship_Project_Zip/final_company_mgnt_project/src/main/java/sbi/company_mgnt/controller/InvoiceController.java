package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Invoice;
import sbi.company_mgnt.serviceimple.CreateInvoiceServiceImple;
import sbi.company_mgnt.serviceimple.DeleteInvoiceServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllInvoiceServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdInvoiceServiceImple;
import sbi.company_mgnt.serviceimple.UpdateInvoiceServiceImple;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    @Autowired
    private CreateInvoiceServiceImple createInvoiceServiceImple;

    @Autowired
    private UpdateInvoiceServiceImple updateInvoiceServiceImple;

    @Autowired
    private DeleteInvoiceServiceImple deleteInvoiceServiceImple;

    @Autowired
    private FetchByIdInvoiceServiceImple fetchByIdInvoiceServiceImple;

    @Autowired
    private FetchAllInvoiceServiceImple fetchAllInvoiceServiceImple;

    public InvoiceController() {
        super();
    }

    public InvoiceController(
            CreateInvoiceServiceImple createInvoiceServiceImple,
            UpdateInvoiceServiceImple updateInvoiceServiceImple,
            DeleteInvoiceServiceImple deleteInvoiceServiceImple,
            FetchByIdInvoiceServiceImple fetchByIdInvoiceServiceImple,
            FetchAllInvoiceServiceImple fetchAllInvoiceServiceImple) {

        super();
        this.createInvoiceServiceImple = createInvoiceServiceImple;
        this.updateInvoiceServiceImple = updateInvoiceServiceImple;
        this.deleteInvoiceServiceImple = deleteInvoiceServiceImple;
        this.fetchByIdInvoiceServiceImple = fetchByIdInvoiceServiceImple;
        this.fetchAllInvoiceServiceImple = fetchAllInvoiceServiceImple;
    }

    @GetMapping("/allInvoices")
    public ResponseEntity<List<Invoice>> getAllInvoices() {

        List<Invoice> list =
                fetchAllInvoiceServiceImple.fetchAllInvoices();

        return new ResponseEntity<List<Invoice>>(list, HttpStatus.OK);
    }

    @GetMapping("/singleInvoice/{id}")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable int id) {

        Invoice i1 =
                fetchByIdInvoiceServiceImple.fetchInvoiceById(id);

        return new ResponseEntity<Invoice>(i1, HttpStatus.OK);
    }

    @PutMapping("/updateInvoice/{id}")
    public ResponseEntity<Invoice> updateInvoice(
            @RequestBody Invoice invoice,
            @PathVariable int id) {

        Invoice i1 =
                updateInvoiceServiceImple.updateInvoice(invoice, id);

        return new ResponseEntity<Invoice>(i1, HttpStatus.CREATED);
    }

    @DeleteMapping("/deleteInvoice/{id}")
    public void deleteInvoice(@PathVariable int id) {

        deleteInvoiceServiceImple.deleteInvoice(id);

    }

    @PostMapping("/saveInvoice")
    public ResponseEntity<Invoice> saveInvoice(
            @RequestBody Invoice invoice) {

        Invoice i1 =
                createInvoiceServiceImple.addInvoice(invoice);

        return new ResponseEntity<Invoice>(i1, HttpStatus.CREATED);
    }
}