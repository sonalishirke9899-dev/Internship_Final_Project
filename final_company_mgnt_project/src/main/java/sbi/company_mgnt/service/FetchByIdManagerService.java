package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Manager;

public interface FetchByIdManagerService {
    Manager fetchManagerById(int id);
}