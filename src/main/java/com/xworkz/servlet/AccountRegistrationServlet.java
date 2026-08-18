package com.xworkz.servlet;

import constants.Gender;
import dto.FormDto;
import entity.FormEntity;
import service.FormServiceDao;
import service.impl.FormServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/register")
public class AccountRegistrationServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        //Processing a data taking from the URL
        String name=servletRequest.getParameter("userName");
        String email=servletRequest.getParameter("userEmail");
        String password=servletRequest.getParameter("userPassword");
        String number=servletRequest.getParameter("userNumber");
        String address=servletRequest.getParameter("userAddress");
        String pincode=servletRequest.getParameter("userPincode");
        String gender=servletRequest.getParameter("userGender");

        FormEntity formEntity= new FormEntity();
        formEntity.setUserName(name);
        formEntity.setUserEmail(email);
        formEntity.setUserPassword(password);
        formEntity.setPhoneNumber(Long.parseLong(number));
        formEntity.setAddress(address);
        formEntity.setPincode(Integer.parseInt(pincode));
        formEntity.setGender(Gender.valueOf(gender.toUpperCase()));

//        System.out.println(formDto);

        FormServiceDao formServiceDao= new FormServiceImpl();
        formServiceDao.validateAndSave(formEntity);

        PrintWriter printWriter= servletResponse.getWriter();
        printWriter.print("Thank you! your account has been successfully created");
    }
}
