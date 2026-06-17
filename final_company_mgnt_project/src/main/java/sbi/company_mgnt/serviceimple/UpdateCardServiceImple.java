package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Card;
import sbi.company_mgnt.repository.CardRepository;
import sbi.company_mgnt.service.UpdateCardService;

@Service
public class UpdateCardServiceImple implements UpdateCardService {

    @Autowired
    private CardRepository cardRepository;

    public UpdateCardServiceImple() {
        super();
    }

    public UpdateCardServiceImple(CardRepository cardRepository) {
        super();
        this.cardRepository = cardRepository;
    }

    @Override
    public Card updateCard(Card card, int id) {

        Card c1 = cardRepository.findById(id).get();

        c1.setAmount(card.getAmount());
        c1.setUser(card.getUser());

        return cardRepository.save(c1);
    }
}