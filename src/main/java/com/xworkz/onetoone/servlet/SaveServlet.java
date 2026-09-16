package com.xworkz.onetoone.servlet;

import com.xworkz.onetoone.doctor.Doctor;
import com.xworkz.onetoone.patient.Patient;
import com.xworkz.onetoone.service.DoctorServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/save")
public class SaveServlet extends GenericServlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String doctorId=servletRequest.getParameter("doctorId");
        String doctorName=servletRequest.getParameter("doctorName");
        String specialization=servletRequest.getParameter("specialization");
        String patientId=servletRequest.getParameter("patientId");
        String patientName=servletRequest.getParameter("patientName");
        String patientEmail=servletRequest.getParameter("patientEmail");

        Patient patient= new Patient();
        patient.setPatientId(Integer.parseInt(patientId));
        patient.setPatientName(patientName);
        patient.setPatientEmail(patientEmail);

        Doctor doctor= new Doctor();
        doctor.setDoctorId(Integer.parseInt(doctorId));
        doctor.setDoctorName(doctorName);
        doctor.setDoctorSpecialization(specialization);


        DoctorServiceImpl doctorService= new DoctorServiceImpl();
        boolean isDataAdded=doctorService.saveData(patient,doctor);

        if(isDataAdded){
            PrintWriter printWriter= servletResponse.getWriter();
            printWriter.print("ONE TO ONE DATA ADDED SUCCESSFULLY!!!");
        }

        else{
            PrintWriter printWriter= servletResponse.getWriter();
            printWriter.print("ERROR!! IN ADDING A DATA");
        }
    }
}
