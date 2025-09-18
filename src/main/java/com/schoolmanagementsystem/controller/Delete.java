package com.schoolmanagementsystem.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.schoolmanagementsystem.service.StudentService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class Delete extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id=Integer.parseInt(req.getParameter("id"));
		
		StudentService studentService=new StudentService();
		int res=studentService.delete(id);
		
		if(res!=0) {
			PrintWriter printWriter=resp.getWriter();
			printWriter.print("<h1> Deleted Successful<h1>");
			RequestDispatcher dispatcher=req.getRequestDispatcher("Welcome.jsp");
			dispatcher.forward(req, resp);
		}else {
			PrintWriter printWriter=resp.getWriter();
			printWriter.print("<h1> Deleted UnSuccessful<h1>");
			RequestDispatcher dispatcher=req.getRequestDispatcher("Welcome.jsp");
			dispatcher.forward(req, resp);
		}
	}
}
