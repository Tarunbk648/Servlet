package dao;

import dto.FormDto;
import entity.FormEntity;

public interface FormDao {
    boolean saveData(FormEntity formEntity);
}
