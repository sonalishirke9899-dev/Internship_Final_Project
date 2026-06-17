package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Country;

public interface FetchAllCountryService {

    List<Country> fetchAllCountries();

}