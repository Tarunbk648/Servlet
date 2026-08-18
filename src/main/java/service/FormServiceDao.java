package service;

import dao.FormDao;
import dto.FormDto;
import entity.FormEntity;

public interface FormServiceDao {
    boolean validateAndSave(FormEntity formEntity);
}
