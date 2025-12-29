import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.Date;

public class DisplayServlet extends HttpServlet {
    
    public void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        Date timestamp = new Date();
        
        // Set response content type
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Display the data
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Registration Successful</title>");
        out.println("<style>");
        out.println("body {font-family: Arial; padding: 20px; background: #e8f4f8;}");
        out.println(".card {background: white; padding: 20px; border-radius: 10px; max-width: 500px;}");
        out.println("h2 {color: green;}");
        out.println("table {width: 100%; border-collapse: collapse;}");
        out.println("td {padding: 10px; border-bottom: 1px solid #ddd;}");
        out.println(".label {font-weight: bold; color: #555;}");
        out.println("</style></head>");
        out.println("<body>");
        
        out.println("<div class='card'>");
        out.println("<h2>✓ Registration Successful!</h2>");
        out.println("<p>Student details have been saved.</p>");
        
        out.println("<table>");
        out.println("<tr><td class='label'>Name:</td><td>" + name + "</td></tr>");
        out.println("<tr><td class='label'>Email:</td><td>" + email + "</td></tr>");
        out.println("<tr><td class='label'>Course:</td><td>" + course + "</td></tr>");
        out.println("<tr><td class='label'>Registration Time:</td><td>" + timestamp + "</td></tr>");
        out.println("</table>");
        
        out.println("<br><a href='Register.html'>← Register Another Student</a>");
        out.println("</div>");
        out.println("</body></html>");
        
        out.close();
    }
}