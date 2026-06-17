package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Card;
import sbi.company_mgnt.repository.CardRepository;
import sbi.company_mgnt.service.FetchByIdCardService;

@Service
public class FetchByIdCardServiceImple
        implements FetchByIdCardService {

    @Autowired
    private CardRepository cardRepository;

    @Override
    public Card fetchCardById(int id) {

        return cardRepository.findById(id).get();
    }
}