package service.impl;

import dao.RealEstateDao;
import dao.impl.RealEstateDaoImpl;
import entity.RealEstateEntity;
import service.RealEstateServletDao;

public class RealEstateServiceImpl implements RealEstateServletDao {
    RealEstateDao realEstateDao = new RealEstateDaoImpl();

    @Override
    public boolean validateAndSave(RealEstateEntity realEstateEntity) {
        if (realEstateEntity != null) {
            return realEstateDao.saveData(realEstateEntity);
        }
        return false;
    }
}
