package project01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class A {
	public static void main(String[] args) throws Exception {
		System.out.println("Hello Java");
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("connected Succesfully");
		String root="jdbc:mysql://localhost:3306/student";
		String url="root";
		String pass="Vasu!@09";
		String str="Select * from student.student";
		Connection con = DriverManager.getConnection(root, url, pass);
		Statement sta = con.createStatement();
		ResultSet exe = sta.executeQuery(str);
		while(exe.next()) {
			int a=exe.getInt("rollNo");
			String b=exe.getString("name");
			String c=exe.getString("course");
			int d=exe.getInt("percentage");			
			System.out.println(a+" "+b+""+c+" "+d);
		}
		con.close();
		sta.close();
		exe.close();
	}
}
