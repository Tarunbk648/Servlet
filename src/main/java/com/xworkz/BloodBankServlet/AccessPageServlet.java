package com.xworkz.BloodBankServlet;


import dto.BloodBankDto;
import service.BloodBankServiceDao;
import service.impl.BloodBankServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/register")
public class AccessPageServlet extends GenericServlet {

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String name=servletRequest.getParameter("userName");
        String email=servletRequest.getParameter("userEmail");
        String password=servletRequest.getParameter("userPassword");
        String address=servletRequest.getParameter("userAddress");

        BloodBankDto bloodBankDto= new BloodBankDto();
        bloodBankDto.setUserName(name);
        bloodBankDto.setUserEmail(email);
        bloodBankDto.setUserPassword(password);
        bloodBankDto.setUserAddress(address);

        System.out.println(bloodBankDto);

        BloodBankServiceDao bloodBankServiceDao= new BloodBankServiceImpl();
        bloodBankServiceDao.validateAndSave(bloodBankDto);

        PrintWriter printWriter=servletResponse.getWriter();
        printWriter.print("THANK YOU FOR YOUR RESPONSE!!!");

    }
}
