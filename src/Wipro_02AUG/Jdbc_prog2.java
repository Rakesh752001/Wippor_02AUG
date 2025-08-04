package Wipro_02AUG;
import java.sql.*;
class DBConn{
	String url="jdbc:mysql://localhost:3306/demodb";
	String userName="root";
	String password="Rakesh@752001";
	
	void readDB() throws SQLException {
		String q1="select * from student ";
		Connection con=DriverManager.getConnection(url,userName,password);
		PreparedStatement ps=con.prepareStatement(q1);
		ResultSet rs=ps.executeQuery();
		
		while(rs.next()) {
		System.out.print(rs.getInt(1));
		System.out.print("\t" + rs.getString(2));
		System.out.print("\t" + rs.getInt(3));
		System.out.print("\t" + rs.getInt(4));
		System.out.print("\t" + rs.getInt(5));
		System.out.println();
		
	
		}
	}	
	void insertDB() throws SQLException{
		String q1="insert into student (regno, name, m1, m2, m3) values (?,?,?,?,?)";

			Connection con=DriverManager.getConnection(url,userName,password);
			PreparedStatement  ps =con.prepareStatement(q1);
			ps.setInt(1,117);
			ps.setString(2, "Sunil");
			ps.setInt(3, 70);
			ps.setInt(4, 85);
			ps.setInt(5, 85); 
			int n =ps.executeUpdate();
			System.out.println(n + " row got updated");
			}
	void updateDB() throws SQLException{
		String q1="update student set m1=? where regno=?";

		Connection con=DriverManager.getConnection(url,userName,password);
		PreparedStatement  ps =con.prepareStatement(q1);
		ps.setInt(1,111);
		ps.setInt(2, 112);
		
	
		int n =ps.executeUpdate();
		System.out.println(n + " row got updated");
		}
	void deleteDB() throws SQLException{
		String q1="delete from student where regno=?";

		Connection con=DriverManager.getConnection(url,userName,password);
		PreparedStatement  ps =con.prepareStatement(q1);
		ps.setInt(1,114);
		
		
	
		int n =ps.executeUpdate();
		System.out.println(n + " row got updated");
		}
}



public class Jdbc_prog2 {
	public static void main(String[] args)  {
		try {
		DBConn d= new DBConn();
	d.deleteDB();
		d.updateDB();
		d.readDB();
		d.insertDB();
		}catch(Exception e) {
		e.printStackTrace();
	}
	}
}

