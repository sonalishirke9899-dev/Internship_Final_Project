package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.DeleteTypeService;

@Service
public class DeleteTypeServiceImple implements DeleteTypeService {

    @Autowired
    private TypeRepository typeRepository;
    

    public DeleteTypeServiceImple(TypeRepository typeRepository) {
		super();
		this.typeRepository = typeRepository;
	}


	public DeleteTypeServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteType(int id) {
        typeRepository.deleteById(id);
    }
}