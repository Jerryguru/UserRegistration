package org.example.controller;

import org.example.util.DBUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
//Handels  POST Request for (Form Submission)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 1. Get Data From the Request (it Hides the request body)
       String name = request.getParameter("userName");
      String email = request.getParameter("userEmail");
     String city = request.getParameter("userCity");
     response.setContentType("text/html");
     PrintWriter out = response.getWriter();

     // 2. We Need To Use The DataBase Logic (JDBC)
        try (Connection con = DBUtil.getConnection()){
            System.out.println("Con = "+ con);
String sql = "INSERT INTO USERS(name,email,city)VALUES(?,?,?)";
            PreparedStatement psmt = con.prepareStatement(sql);
            psmt.setString(1,name);
            psmt.setString(2,email);
            psmt.setString(3,city);

        int count =   psmt.executeUpdate();
        if (count > 0 ){
            out.println("<h3 style='color:green;'>User Registerd Successfully!</h3>");
        }else {
            out.println("<h3 style='color:green;'>Registration Failed !</h3>");
        }
        con.close();
        }catch (Exception e){
out.println("Error: "+e.getMessage());
        }

    }

}
