package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Country;

public interface FetchByIdCountryService {

    Country fetchCountryById(int id);

}