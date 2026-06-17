package sbi.company_mgnt.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.User;
import sbi.company_mgnt.repository.UserRepository;
import sbi.company_mgnt.service.FetchAllUserService;

@Service
public class FetchAllUserServiceImple implements FetchAllUserService {

    @Autowired
    private UserRepository userRepository;
    

    public FetchAllUserServiceImple(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public FetchAllUserServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public List<User> fetchAllUsers() {
        return userRepository.findAll();
    }
}