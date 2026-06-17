package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Card;
import sbi.company_mgnt.repository.CardRepository;
import sbi.company_mgnt.service.FetchAllCardService;

@Service
public class FetchAllCardServiceImple implements FetchAllCardService {

    @Autowired
    private CardRepository cardRepository;

    public FetchAllCardServiceImple() {
        super();
    }

    public FetchAllCardServiceImple(CardRepository cardRepository) {
        super();
        this.cardRepository = cardRepository;
    }

    @Override
    public List<Card> fetchAllCards() {
        return cardRepository.findAll();
    }
}