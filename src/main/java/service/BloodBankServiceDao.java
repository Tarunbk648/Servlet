package service;

import dto.BloodBankDto;

public interface BloodBankServiceDao {
    boolean validateAndSave(BloodBankDto bloodBankDto);
}
