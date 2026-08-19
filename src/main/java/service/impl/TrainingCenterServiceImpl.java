package service.impl;

import dao.TrainingCenterDao;
import dao.impl.TrainingCenterDaoImpl;
import dto.TrainingCenterDto;
import entity.TrainingCenterEntity;
import service.TariningCenterServiceDao;

public class TrainingCenterServiceImpl implements TariningCenterServiceDao {
TrainingCenterDao trainingCenterDao= new TrainingCenterDaoImpl();
    public boolean validateAndSave(TrainingCenterDto trainingCenterDto){
        TrainingCenterEntity trainingCenterEntity= new TrainingCenterEntity();
        trainingCenterEntity.setStudentId(trainingCenterDto.getStudentId());
        trainingCenterEntity.setStudentName(trainingCenterDto.getStudentName());
        trainingCenterEntity.setStudentEmail(trainingCenterDto.getStudentEmail());
        trainingCenterEntity.setStudentPassword(trainingCenterDto.getStudentPassword());
        trainingCenterEntity.setStudentAddress(trainingCenterDto.getStudentAddress());

        return trainingCenterDao.save(trainingCenterEntity);
    }
}
