package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.repository.UserRepository;
import sbi.company_mgnt.service.DeleteUserService;

@Service
public class DeleteUserServiceImple implements DeleteUserService {

    @Autowired
    private UserRepository userRepository;
    

    public DeleteUserServiceImple(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public DeleteUserServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
}