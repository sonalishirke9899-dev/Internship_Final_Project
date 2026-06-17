package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.CreateTypeService;

@Service
public class CreateTypeServiceImple implements CreateTypeService {

    @Autowired
    private TypeRepository typeRepository;
    

    public CreateTypeServiceImple(TypeRepository typeRepository) {
		super();
		this.typeRepository = typeRepository;
	}


	public CreateTypeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Type addType(Type type) {
        return typeRepository.save(type);
    }
}