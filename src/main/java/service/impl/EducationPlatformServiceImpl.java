package service.impl;

import dao.EducationPlatformDao;
import dao.impl.EducationPlatformImpl;
import dto.EducationPlatformDto;
import entity.EducationPlatformEntity;
import service.EducationPlatformServiceDao;

public class EducationPlatformServiceImpl implements EducationPlatformServiceDao {
    EducationPlatformDao educationPlatformDao = new EducationPlatformImpl();

    @Override
    public void validateAndSave(EducationPlatformEntity educationPlatformEntity) {
        if (educationPlatformEntity.getUserName() != null && educationPlatformEntity.getUserEmail() != null && educationPlatformEntity.getPassword() != null) {
            educationPlatformDao.saveData(educationPlatformEntity);
        }
    }
}
