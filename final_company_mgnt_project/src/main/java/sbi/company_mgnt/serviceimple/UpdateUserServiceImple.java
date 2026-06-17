package sbi.company_mgnt.serviceimple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import sbi.company_mgnt.entity.User;
import sbi.company_mgnt.repository.UserRepository;
import sbi.company_mgnt.service.UpdateUserService;

@Service
public class UpdateUserServiceImple implements UpdateUserService {

    @Autowired
    private UserRepository userRepository;
    

    public UpdateUserServiceImple(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	public UpdateUserServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
    public User updateUser(User user, int id) {

        User u1 = userRepository.findById(id).get();

        u1.setName(user.getName());
        u1.setAdhar(user.getAdhar());
        u1.setPanNo(user.getPanNo());
        u1.setMailId(user.getMailId());
        u1.setDob(user.getDob());
        u1.setMobileNo(user.getMobileNo());
        u1.setAddresses(user.getAddresses());
        u1.setRole(user.getRole());

        return userRepository.save(u1);
    }
}