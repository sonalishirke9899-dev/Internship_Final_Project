package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Country;

public interface UpdateCountryService {

    Country updateCountry(Country country,int id);

}