package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.UpdateTypeService;

@Service
public class UpdateTypeServiceImple implements UpdateTypeService {

    @Autowired
    private TypeRepository typeRepository;
    

    public UpdateTypeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	public UpdateTypeServiceImple(TypeRepository typeRepository) {
		super();
		this.typeRepository = typeRepository;
	}


	@Override
    public Type updateType(Type type, int id) {

        Type t1 = typeRepository.findById(id).get();

        t1.setName(type.getName());

        return typeRepository.save(t1);
    }
}