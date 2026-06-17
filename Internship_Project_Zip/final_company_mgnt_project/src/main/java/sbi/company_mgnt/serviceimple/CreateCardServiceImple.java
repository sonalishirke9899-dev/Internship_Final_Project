package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Card;
import sbi.company_mgnt.repository.CardRepository;
import sbi.company_mgnt.service.CreateCardService;

@Service
public class CreateCardServiceImple
        implements CreateCardService {

    @Autowired
    private CardRepository cardRepository;

    public CreateCardServiceImple() {
        super();
    }

    public CreateCardServiceImple(
            CardRepository cardRepository) {
        super();
        this.cardRepository = cardRepository;
    }

    @Override
    public Card addCard(Card card) {
        return cardRepository.save(card);
    }
}