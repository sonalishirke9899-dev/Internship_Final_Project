package sbi.company_mgnt.service;

import sbi.company_mgnt.entity.Manager;

public interface UpdateManagerService {
    Manager updateManager(Manager manager, int id);
}