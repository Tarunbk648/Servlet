package com.xworkz.RealEstateServlet;

import com.sun.corba.se.spi.protocol.RequestDispatcherDefault;
import entity.RealEstateEntity;
import service.RealEstateServletDao;
import service.impl.RealEstateServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/access")
public class LoginAccessServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String id=servletRequest.getParameter("userId");
        String userName= servletRequest.getParameter("userName");
        String userEmail=servletRequest.getParameter("userEmail");

        RealEstateEntity realEstateEntity= new RealEstateEntity();
        realEstateEntity.setUser_Id(Integer.parseInt(id));
        realEstateEntity.setUser_Name(userName);
        realEstateEntity.setUser_Email(userEmail);

        System.out.println(realEstateEntity);

        RealEstateServletDao realEstateServletDao= new RealEstateServiceImpl();
        realEstateServletDao.validateAndSave(realEstateEntity);

        PrintWriter printWriter= servletResponse.getWriter();
        printWriter.print("THNAK YOU FOR YOUR RESPONSE!!!");

    }
 }
