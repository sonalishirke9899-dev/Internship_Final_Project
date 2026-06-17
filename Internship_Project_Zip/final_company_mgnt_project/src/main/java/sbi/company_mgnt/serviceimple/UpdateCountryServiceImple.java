package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Country;
import sbi.company_mgnt.repository.CountryRepository;
import sbi.company_mgnt.service.UpdateCountryService;

@Service
public class UpdateCountryServiceImple implements UpdateCountryService{

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public Country updateCountry(Country country, int id) {

        Country c1 = countryRepository.findById(id).get();

        c1.setName(country.getName());
        c1.setRegion(country.getRegion());
        c1.setStates(country.getStates());

        return countryRepository.save(c1);
    }
}