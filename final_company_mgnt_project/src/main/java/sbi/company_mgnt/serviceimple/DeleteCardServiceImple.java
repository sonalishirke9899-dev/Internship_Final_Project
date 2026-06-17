package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CardRepository;
import sbi.company_mgnt.service.DeleteCardService;

@Service
public class DeleteCardServiceImple implements DeleteCardService {

    @Autowired
    private CardRepository cardRepository;

    public DeleteCardServiceImple() {
        super();
    }

    public DeleteCardServiceImple(CardRepository cardRepository) {
        super();
        this.cardRepository = cardRepository;
    }

    @Override
    public void deleteCard(int id) {
        cardRepository.deleteById(id);
    }
}