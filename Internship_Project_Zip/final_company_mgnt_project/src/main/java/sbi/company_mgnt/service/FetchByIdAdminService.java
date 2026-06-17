package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Admin;

public interface FetchByIdAdminService {
    Admin fetchAdminById(int id);
}