package service;

import dto.TrainingCenterDto;

public interface TariningCenterServiceDao {
    boolean validateAndSave(TrainingCenterDto trainingCenterDto);
}
