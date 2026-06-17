package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.User;

public interface FetchByIdUserService {
    User fetchUserById(int id);
}