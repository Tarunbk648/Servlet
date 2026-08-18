package service.impl;

import dao.FormDao;
import dao.impl.FormDaoImpl;
import dto.FormDto;
import entity.FormEntity;
import service.FormServiceDao;

public class FormServiceImpl implements FormServiceDao {
    FormDao formDao= new FormDaoImpl();
    @Override
    public boolean validateAndSave(FormEntity formEntity) {
        if(formEntity.getUserName()!=null && formEntity.getUserEmail()!=null && formEntity.getUserPassword()!=null && formEntity.getAddress()!=null && formEntity.getPhoneNumber()!=0 && formEntity.getPincode()!=0){
            return formDao.saveData(formEntity);
        }
        return false;
    }
}
