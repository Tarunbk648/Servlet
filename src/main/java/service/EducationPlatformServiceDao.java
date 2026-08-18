package service;

import dto.EducationPlatformDto;
import entity.EducationPlatformEntity;

public interface EducationPlatformServiceDao {
    void validateAndSave(EducationPlatformEntity educationPlatformEntity);
}
