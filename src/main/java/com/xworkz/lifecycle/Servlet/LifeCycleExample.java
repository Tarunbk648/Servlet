package com.xworkz.lifecycle.Servlet;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/lifecycle")
public class LifeCycleExample extends HttpServlet {
    public  LifeCycleExample(){    //Default constructor used to create object invoke only once
        System.out.println("LifeCycleExample constructor");
    }


    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {  //Invoke multiple times based on request
        System.out.println("LifeCycleExample service");
    }


    @Override
    public void destroy() { //Invoke Only once
        System.out.println("LifeCycleExample destroy");
    }



    @Override
    public void init(ServletConfig config) throws ServletException {  //Servlet config object is created in order to initialize the servlet object
        System.out.println("Initializing servlet Object");
    }


}
