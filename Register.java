package a;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.sql.*;
import oracle.jdbc.*;

@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Register() 
    {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("reg_name");
		String phone = request.getParameter("reg_phone");
		String mail = request.getParameter("reg_mail");
		String room = request.getParameter("reg_room");
		String pass = request.getParameter("reg_pass");
		String gender = request.getParameter("reg_gender");
		
		System.out.println("name: "+name);
		try{Class.forName("oracle.jdbc.driver.OracleDriver");  
			
    		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","bb","bb");
    		  
    		Statement stmt = con.createStatement();
    		
    		stmt.executeUpdate("insert into registration values(uid_count.nextval,'"+name+"','"+phone+"','"+mail+"','"+room+"','"+pass+"','"+ gender +"')");
    		con.close();
    		
    	}catch(Exception e){
    		response.getWriter().append("Already Registered "+e);
    	}
 }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
    
}