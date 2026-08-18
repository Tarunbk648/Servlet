package service;

import entity.RealEstateEntity;

public interface RealEstateServletDao {
    boolean validateAndSave(RealEstateEntity realEstateEntity);
}
