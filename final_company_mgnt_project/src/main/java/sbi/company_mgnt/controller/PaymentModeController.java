package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.PaymentMode;
import sbi.company_mgnt.serviceimple.CreatePaymentModeServiceImple;
import sbi.company_mgnt.serviceimple.DeletePaymentModeServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllPaymentModeServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdPaymentModeServiceImple;
import sbi.company_mgnt.serviceimple.UpdatePaymentModeServiceImple;

@RestController
@RequestMapping("/paymentMode")
public class PaymentModeController {

    @Autowired
    private CreatePaymentModeServiceImple createPaymentModeServiceImple;

    @Autowired
    private FetchAllPaymentModeServiceImple fetchAllPaymentModeServiceImple;

    @Autowired
    private FetchByIdPaymentModeServiceImple fetchByIdPaymentModeServiceImple;

    @Autowired
    private UpdatePaymentModeServiceImple updatePaymentModeServiceImple;

    @Autowired
    private DeletePaymentModeServiceImple deletePaymentModeServiceImple;

    public PaymentModeController() {
        super();
    }

    public PaymentModeController(
            CreatePaymentModeServiceImple createPaymentModeServiceImple,
            FetchAllPaymentModeServiceImple fetchAllPaymentModeServiceImple,
            FetchByIdPaymentModeServiceImple fetchByIdPaymentModeServiceImple,
            UpdatePaymentModeServiceImple updatePaymentModeServiceImple,
            DeletePaymentModeServiceImple deletePaymentModeServiceImple) {

        super();
        this.createPaymentModeServiceImple = createPaymentModeServiceImple;
        this.fetchAllPaymentModeServiceImple = fetchAllPaymentModeServiceImple;
        this.fetchByIdPaymentModeServiceImple = fetchByIdPaymentModeServiceImple;
        this.updatePaymentModeServiceImple = updatePaymentModeServiceImple;
        this.deletePaymentModeServiceImple = deletePaymentModeServiceImple;
    }

    @GetMapping("/allPaymentModes")
    public ResponseEntity<List<PaymentMode>> getAllPaymentModes() {

        List<PaymentMode> list =
                fetchAllPaymentModeServiceImple.fetchAllPaymentModes();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singlePaymentMode/{id}")
    public ResponseEntity<PaymentMode> getPaymentModeById(
            @PathVariable int id) {

        PaymentMode paymentMode =
                fetchByIdPaymentModeServiceImple.fetchPaymentModeById(id);

        return new ResponseEntity<>(paymentMode, HttpStatus.OK);
    }

    @PostMapping("/savePaymentMode")
    public ResponseEntity<PaymentMode> savePaymentMode(
            @RequestBody PaymentMode paymentMode) {

        PaymentMode pm =
                createPaymentModeServiceImple.addPaymentMode(paymentMode);

        return new ResponseEntity<>(pm, HttpStatus.CREATED);
    }

    @PutMapping("/updatePaymentMode/{id}")
    public ResponseEntity<PaymentMode> updatePaymentMode(
            @RequestBody PaymentMode paymentMode,
            @PathVariable int id) {

        PaymentMode pm =
                updatePaymentModeServiceImple.updatePaymentMode(paymentMode, id);

        return new ResponseEntity<>(pm, HttpStatus.OK);
    }

    @DeleteMapping("/deletePaymentMode/{id}")
    public void deletePaymentMode(@PathVariable int id) {

        deletePaymentModeServiceImple.deletePaymentMode(id);
    }
}