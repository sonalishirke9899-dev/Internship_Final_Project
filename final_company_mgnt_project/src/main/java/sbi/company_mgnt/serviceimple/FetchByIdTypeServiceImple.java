package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.FetchByIdTypeService;

@Service
public class FetchByIdTypeServiceImple implements FetchByIdTypeService {

    @Autowired
    private TypeRepository typeRepository;
    

    public FetchByIdTypeServiceImple(TypeRepository typeRepository) {
		super();
		this.typeRepository = typeRepository;
	}


	public FetchByIdTypeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public Type fetchTypeById(int id) {
        return typeRepository.findById(id).get();
    }
}