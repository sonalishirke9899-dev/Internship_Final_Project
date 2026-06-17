package sbi.company_mgnt.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import sbi.company_mgnt.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
