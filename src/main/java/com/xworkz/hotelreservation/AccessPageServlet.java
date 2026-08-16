package com.xworkz.hotelreservation;

import com.sun.corba.se.spi.protocol.RequestDispatcherDefault;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;


@WebServlet("/access")
public class AccessPageServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException, IOException {
        RequestDispatcher rd= servletRequest.getRequestDispatcher("AccessPage.jsp");
        rd.forward(servletRequest, servletResponse);

    }
}
