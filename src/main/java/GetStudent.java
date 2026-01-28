

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class GetStudent extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/servletdb";
	String username = "root";
	String password = "pass123";
	Connection con = null;
	Statement stmt = null;
	ResultSet rs = null;
	PrintWriter pw = null;
	public void init() {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url, username, password);
		System.out.println("Driver is loaded and connection is established");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void service(HttpServletRequest req, HttpServletResponse res) {
	try {
		 pw = res.getWriter();
		String query = "select * from student";
		stmt=con.createStatement();
		rs = stmt.executeQuery(query);
		while(rs.next()) {
			int roll = rs.getInt(1);
			String name = rs.getString(2);
			int marks = rs.getInt(3);
			pw.println(roll + " " + name + " " + marks);
		}
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	}
	public void destroy() {
		try {
			con.close();
			stmt.close();
			rs.close();
			pw.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	
	}

}
