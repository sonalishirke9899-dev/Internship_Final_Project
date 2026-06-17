package sbi.company_mgnt.service;

import java.util.List;
import sbi.company_mgnt.entity.Manager;

public interface FetchAllManagerService {
    List<Manager> fetchAllManagers();
}