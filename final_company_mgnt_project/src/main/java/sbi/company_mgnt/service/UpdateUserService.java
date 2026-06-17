package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.User;

public interface UpdateUserService {
    User updateUser(User user, int id);
}