package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Country;
import sbi.company_mgnt.repository.CountryRepository;
import sbi.company_mgnt.service.FetchAllCountryService;

@Service
public class FetchAllCountryServiceImple implements FetchAllCountryService{

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public List<Country> fetchAllCountries() {
        return countryRepository.findAll();
    }
}