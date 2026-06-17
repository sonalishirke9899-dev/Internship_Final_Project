package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.User;
import sbi.company_mgnt.repository.UserRepository;
import sbi.company_mgnt.service.FetchByIdUserService;

@Service
public class FetchByIdUserServiceImple implements FetchByIdUserService {

    @Autowired
    private UserRepository userRepository;
    

    public FetchByIdUserServiceImple(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public FetchByIdUserServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public User fetchUserById(int id) {
        return userRepository.findById(id).get();
    }
}