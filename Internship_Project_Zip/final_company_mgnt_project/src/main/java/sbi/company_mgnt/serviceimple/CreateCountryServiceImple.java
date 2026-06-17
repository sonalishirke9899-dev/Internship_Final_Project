package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Country;
import sbi.company_mgnt.repository.CountryRepository;
import sbi.company_mgnt.service.CreateCountryService;

@Service
public class CreateCountryServiceImple implements CreateCountryService{

    @Autowired
    private CountryRepository countryRepository;

    public CreateCountryServiceImple() {
        super();
    }

    public CreateCountryServiceImple(CountryRepository countryRepository) {
        super();
        this.countryRepository = countryRepository;
    }

    @Override
    public Country addCountry(Country country) {
        return countryRepository.save(country);
    }
}