package Dao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String query = "SELECT * FROM login WHERE uname = ? AND password = ?";
        Connection con = null;
        PreparedStatement psta = null;
        ResultSet res = null;
        
        try {
            con = Dbconnection.getConnection();
            psta = con.prepareStatement(query);
            
            String username = request.getParameter("txtname");
            String password = request.getParameter("txtpwd");
            
            psta.setString(1, username);
            psta.setString(2, password);
            
            res = psta.executeQuery();
            
            if(res.next()) {
                RequestDispatcher rd = request.getRequestDispatcher("Welcome.jsp");
                rd.forward(request, response);
            } else {
                out.println("<html><body>");
                out.println("<h3 style='color:red;'>Invalid username or password!</h3>");
                out.println("<a href='Login.jsp'>Try again</a>");
                out.println("</body></html>");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("<html><body>");
            out.println("<h3 style='color:red;'>Database error: " + e.getMessage() + "</h3>");
            out.println("<a href='Login.jsp'>Try again</a>");
            out.println("</body></html>");
        } finally {
            // Close resources in finally block
            try {
                if (res != null) res.close();
                if (psta != null) psta.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
