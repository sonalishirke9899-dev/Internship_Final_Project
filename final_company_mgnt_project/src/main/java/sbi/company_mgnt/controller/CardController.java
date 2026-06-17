package sbi.company_mgnt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sbi.company_mgnt.entity.Card;
import sbi.company_mgnt.serviceimple.CreateCardServiceImple;
import sbi.company_mgnt.serviceimple.DeleteCardServiceImple;
import sbi.company_mgnt.serviceimple.FetchAllCardServiceImple;
import sbi.company_mgnt.serviceimple.FetchByIdCardServiceImple;
import sbi.company_mgnt.serviceimple.UpdateCardServiceImple;

@RestController
@RequestMapping("/card")
public class CardController {

    @Autowired
    private CreateCardServiceImple createCardServiceImple;

    @Autowired
    private FetchAllCardServiceImple fetchAllCardServiceImple;

    @Autowired
    private FetchByIdCardServiceImple fetchByIdCardServiceImple;

    @Autowired
    private UpdateCardServiceImple updateCardServiceImple;

    @Autowired
    private DeleteCardServiceImple deleteCardServiceImple;

    public CardController() {
        super();
    }

    public CardController(
            CreateCardServiceImple createCardServiceImple,
            FetchAllCardServiceImple fetchAllCardServiceImple,
            FetchByIdCardServiceImple fetchByIdCardServiceImple,
            UpdateCardServiceImple updateCardServiceImple,
            DeleteCardServiceImple deleteCardServiceImple) {

        super();
        this.createCardServiceImple = createCardServiceImple;
        this.fetchAllCardServiceImple = fetchAllCardServiceImple;
        this.fetchByIdCardServiceImple = fetchByIdCardServiceImple;
        this.updateCardServiceImple = updateCardServiceImple;
        this.deleteCardServiceImple = deleteCardServiceImple;
    }

    @GetMapping("/allCards")
    public ResponseEntity<List<Card>> getAllCards() {

        List<Card> list = fetchAllCardServiceImple.fetchAllCards();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/singleCard/{id}")
    public ResponseEntity<Card> getCardById(@PathVariable int id) {

        Card card = fetchByIdCardServiceImple.fetchCardById(id);

        return new ResponseEntity<>(card, HttpStatus.OK);
    }

    @PostMapping("/saveCard")
    public ResponseEntity<Card> saveCard(@RequestBody Card card) {

        Card c1 = createCardServiceImple.addCard(card);

        return new ResponseEntity<>(c1, HttpStatus.CREATED);
    }

    @PutMapping("/updateCard/{id}")
    public ResponseEntity<Card> updateCard(
            @RequestBody Card card,
            @PathVariable int id) {

        Card c1 = updateCardServiceImple.updateCard(card, id);

        return new ResponseEntity<>(c1, HttpStatus.OK);
    }

    @DeleteMapping("/deleteCard/{id}")
    public void deleteCard(@PathVariable int id) {

        deleteCardServiceImple.deleteCard(id);
    }
}