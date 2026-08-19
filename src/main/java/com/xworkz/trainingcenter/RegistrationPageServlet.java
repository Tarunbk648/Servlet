package com.xworkz.trainingcenter;

import dto.TrainingCenterDto;
import service.TariningCenterServiceDao;
import service.impl.TrainingCenterServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/register")
public class RegistrationPageServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
          String id=servletRequest.getParameter("Student_id");
          String name=servletRequest.getParameter("Student_Name");
          String email=servletRequest.getParameter("Student_Email");
          String password=servletRequest.getParameter("Student_Password");
          String address=servletRequest.getParameter("Student_Address");

        TrainingCenterDto trainingCenterDto= new TrainingCenterDto();
        trainingCenterDto.setStudentId(Integer.parseInt(id));
        trainingCenterDto.setStudentName(name);
        trainingCenterDto.setStudentEmail(email);
        trainingCenterDto.setStudentPassword(password);
        trainingCenterDto.setStudentAddress(address);

        System.out.println(trainingCenterDto);

        TariningCenterServiceDao tariningCenterServiceDao= new TrainingCenterServiceImpl();
        tariningCenterServiceDao.validateAndSave(trainingCenterDto);

        PrintWriter printWriter= servletResponse.getWriter();
        printWriter.print("YOUR ACCOUNT HAS CREATED SUCCESSFULLY!!!");

    }
}
