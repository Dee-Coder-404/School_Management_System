package com.schoolmanagementsystem.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.schoolmanagementsystem.entity.Students;
import com.schoolmanagementsystem.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/save")
public class Register extends HttpServlet{
		@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			int id=Integer.parseInt(req.getParameter("id"));
			String name=req.getParameter("name");
			int age=Integer.parseInt(req.getParameter("age"));
			
			Students std=new Students(id,name,age);
			StudentService studentService=new StudentService();
			
			int res=studentService.save(std);
			
			if(res!=0) {
				PrintWriter printWriter=resp.getWriter();
				printWriter.print("<h1>Registration Succuessful !!!</h1>");
				RequestDispatcher dispatcher=req.getRequestDispatcher("Welcome.jsp");
				dispatcher.forward(req, resp);
				
			}else {
				PrintWriter printWriter=resp.getWriter();
				printWriter.print("<h1>UnSuccuessful !!!</h1>");
				RequestDispatcher dispatcher=req.getRequestDispatcher("Welcome.jsp");
				dispatcher.forward(req, resp);
			}
		}
}
