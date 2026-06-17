package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.FetchAllTypeService;

@Service
public class FetchAllTypeServiceImple implements FetchAllTypeService {

    @Autowired
    private TypeRepository typeRepository;
    

    public FetchAllTypeServiceImple(TypeRepository typeRepository) {
		super();
		this.typeRepository = typeRepository;
	}


	public FetchAllTypeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<Type> fetchAllTypes() {
        return typeRepository.findAll();
    }
}