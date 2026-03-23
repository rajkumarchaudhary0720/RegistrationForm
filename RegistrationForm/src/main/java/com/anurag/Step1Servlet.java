package com.anurag;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/step1")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");

        // ===== COOKIE CODE ADDED =====
        String remember = req.getParameter("remember");

        if(remember != null){

            Cookie c = new Cookie("userName", name);
            c.setMaxAge(7*24*60*60);

            resp.addCookie(c);

        }else{

            Cookie c = new Cookie("userName","");
            c.setMaxAge(0);

            resp.addCookie(c);
        }
        // ===== END COOKIE CODE =====


        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h2>Registration Step 2</h2>");

        out.println("<form action='step2' method='post'>");

        out.println("College: <input type='text' name='college'><br><br>");
        out.println("Branch: <input type='text' name='branch'><br><br>");

        out.println("<input type='hidden' name='name' value='"+name+"'>");
        out.println("<input type='hidden' name='email' value='"+email+"'>");

        out.println("<input type='submit' value='Next'>");

        out.println("</form>");

        out.println("</body></html>");
    }
}