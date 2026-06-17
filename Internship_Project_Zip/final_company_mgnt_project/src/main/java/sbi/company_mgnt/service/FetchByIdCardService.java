package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Card;

public interface FetchByIdCardService {

    Card fetchCardById(int id);

}