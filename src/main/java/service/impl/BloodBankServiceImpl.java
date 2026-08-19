package service.impl;

import dao.BloodBankDao;
import dao.impl.BloodBankDaoImpl;
import dto.BloodBankDto;
import entity.BloodBankEntity;
import service.BloodBankServiceDao;

public class BloodBankServiceImpl implements BloodBankServiceDao {
    BloodBankDao bloodBankDao = new BloodBankDaoImpl();

    @Override
    public boolean validateAndSave(BloodBankDto bloodBankDto) {
        if (bloodBankDto.getUserName() != null && bloodBankDto.getUserEmail() != null && bloodBankDto.getUserPassword() != null && bloodBankDto.getUserAddress() != null) {
            BloodBankEntity bloodBankEntity = new BloodBankEntity();
            bloodBankEntity.setUserName(bloodBankDto.getUserName());
            bloodBankEntity.setUserEmail(bloodBankDto.getUserEmail());
            bloodBankEntity.setUserPassword(bloodBankDto.getUserPassword());
            bloodBankEntity.setUserAddress(bloodBankDto.getUserAddress());
            return bloodBankDao.save(bloodBankEntity);
        }
        return false;
    }
}
