package com.jj.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Register extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("In do Post of Register servlet");

		String name = req.getParameter("name");
		String email = req.getParameter("email");

		PrintWriter out = resp.getWriter();

		out.print("email id=>" + email);
		out.print("Name is=>" + name);

		// resp.sendRedirect("https://www.google.com/search?q="+name);
		
		resp.setContentType("text/html");
		
		if (name.equals("jeevan")) {
			
			//req.setAttribute("name", "JEEVAN BABA");
			
			HttpSession session = req.getSession();
			session.setAttribute("name", "JEEVANFROMSESSION");
			
			RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp");
			rd.forward(req, resp);

		} else {
			out.print("<h1 style='color:red' >name not matching</h1>");
			RequestDispatcher rd = req.getRequestDispatcher("/index.html");
			rd.include(req, resp);
		}

	}
}
