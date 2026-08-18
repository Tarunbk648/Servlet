package com.xworkz.EductionPlatform;

import entity.EducationPlatformEntity;
import service.EducationPlatformServiceDao;
import service.impl.EducationPlatformServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/register")
public class RegistrationPageServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        try {
            String name=servletRequest.getParameter("userName");
            String email=servletRequest.getParameter("userEmail");
            String password=servletRequest.getParameter("userPassword");

            EducationPlatformEntity educationPlatformEntity= new EducationPlatformEntity();
            educationPlatformEntity.setUserName(name);
            educationPlatformEntity.setUserEmail(email);
            educationPlatformEntity.setPassword(password);

            System.out.println(educationPlatformEntity);

            EducationPlatformServiceDao educationPlatformServiceDao= new EducationPlatformServiceImpl();
            educationPlatformServiceDao.validateAndSave(educationPlatformEntity);

            PrintWriter out = servletResponse.getWriter();
            out.println("Registration successful!");

//            RequestDispatcher requestDispatcher = servletRequest.getRequestDispatcher("index.jsp");
//            requestDispatcher.forward(servletRequest, servletResponse);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error in servlet: " + e.getMessage());
            PrintWriter out = servletResponse.getWriter();
            out.println("Error: " + e.getMessage());
        }
    }
}
