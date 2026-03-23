package com.anurag;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/final")
public class FinalServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String college = req.getParameter("college");
        String branch = req.getParameter("branch");
        String skills = req.getParameter("skills");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<h2>Registration Summary</h2>");

        out.println("<h3>Name: "+name+"</h3>");
        out.println("<h3>Email: "+email+"</h3>");
        out.println("<h3>College: "+college+"</h3>");
        out.println("<h3>Branch: "+branch+"</h3>");
        out.println("<h3>Skills: "+skills+"</h3>");
    }
}