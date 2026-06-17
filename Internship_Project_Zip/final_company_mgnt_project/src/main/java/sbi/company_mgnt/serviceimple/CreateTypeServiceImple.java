package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.Type;
import sbi.company_mgnt.repository.TypeRepository;
import sbi.company_mgnt.service.CreateTypeService;

@Service
public class CreateTypeServiceImple
        implements CreateTypeService {

    @Autowired
    private TypeRepository typeRepository;

    public CreateTypeServiceImple() {
        super();
    }

    public CreateTypeServiceImple(
            TypeRepository typeRepository) {
        super();
        this.typeRepository = typeRepository;
    }

    @Override
    public Type addType(Type type) {
        return typeRepository.save(type);
    }
}