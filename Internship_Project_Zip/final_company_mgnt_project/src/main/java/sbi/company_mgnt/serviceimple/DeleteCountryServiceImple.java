package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.CountryRepository;
import sbi.company_mgnt.service.DeleteCountryService;

@Service
public class DeleteCountryServiceImple implements DeleteCountryService{

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public void deleteCountry(int id) {
        countryRepository.deleteById(id);
    }
}