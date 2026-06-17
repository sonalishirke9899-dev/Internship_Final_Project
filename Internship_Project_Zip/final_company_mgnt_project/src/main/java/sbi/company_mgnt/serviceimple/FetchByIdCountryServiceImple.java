package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Country;
import sbi.company_mgnt.repository.CountryRepository;
import sbi.company_mgnt.service.FetchByIdCountryService;

@Service
public class FetchByIdCountryServiceImple implements FetchByIdCountryService{

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public Country fetchCountryById(int id) {
        return countryRepository.findById(id).get();
    }
}