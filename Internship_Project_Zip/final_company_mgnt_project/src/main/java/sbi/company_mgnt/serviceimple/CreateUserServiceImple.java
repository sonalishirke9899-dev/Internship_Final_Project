package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.User;
import sbi.company_mgnt.repository.UserRepository;
import sbi.company_mgnt.service.CreateUserService;

@Service
public class CreateUserServiceImple implements CreateUserService {

    @Autowired
    private UserRepository userRepository;
    

    public CreateUserServiceImple(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public CreateUserServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public User addUser(User user) {
        return userRepository.save(user);
    }
}