package com.xworkz.RealEstateServlet;

import com.sun.corba.se.spi.protocol.RequestDispatcherDefault;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/access")
public class LoginAccessServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        RequestDispatcher rd= servletRequest.getRequestDispatcher("index.jsp");
        rd.forward(servletRequest,servletResponse);
    }
}
