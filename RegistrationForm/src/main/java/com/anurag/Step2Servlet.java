package com.anurag;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/step2")
public class Step2Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        // ===== ADDED LOGIN SESSION CODE =====
        HttpSession session = req.getSession();

        String name = req.getParameter("name");
        String email = req.getParameter("email");

        session.setAttribute("username", name);
        session.setAttribute("useremail", email);
        // ===== END OF ADDED CODE =====


        String college = req.getParameter("college");
        String branch = req.getParameter("branch");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");

        out.println("<h2>Registration Step 3</h2>");

        out.println("<form action='final' method='post'>");

        out.println("Skills: <input type='text' name='skills'><br><br>");

        out.println("<input type='hidden' name='name' value='"+name+"'>");
        out.println("<input type='hidden' name='email' value='"+email+"'>");
        out.println("<input type='hidden' name='college' value='"+college+"'>");
        out.println("<input type='hidden' name='branch' value='"+branch+"'>");

        out.println("<input type='submit' value='Finish'>");

        out.println("</form>");

        out.println("</body></html>");
    }
}