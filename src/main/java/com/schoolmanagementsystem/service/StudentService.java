package com.schoolmanagementsystem.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.ArrayList;
import java.util.List;

import com.schoolmanagementsystem.entity.Students;

public class StudentService {
	private static String url="jdbc:postgresql://localhost:5432/School";
	private static String user="postgres";
	private static String pswd="9030";
	static Connection connection;
	static PreparedStatement pstm;
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url,user,pswd);
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	
   // to insert records in database
	public int save(Students s) {
		int res=0;
		String query="INSERT into students values(?,?,?)";
		try {
			PreparedStatement pstm=connection.prepareStatement(query);
			
			pstm.setInt(1, s.getId());
			pstm.setString(2,s.getName());
			pstm.setInt(3, s.getAge());
			
			res=pstm.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	
	
	
	// to fetch details from database
	public List<Students> Fetchcall() {
		
		List<Students> list=new ArrayList<Students>();
		String query="SELECT * from students";
		try {
			PreparedStatement pstm =connection.prepareStatement(query);
			ResultSet rs=pstm.executeQuery();
			while(rs.next()) {
				Students st1=new Students(rs.getInt(1),rs.getString(2),rs.getInt(3));
				list.add(st1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}


	// to update in database
	public int update(Students s) {
		String query= "UPDATE students SET name=?,age=? where id=? ";
		int res=0;
		try {
			PreparedStatement pstm=connection.prepareStatement(query);
			pstm.setString(1, s.getName());
			pstm.setInt(2, s.getAge());
			pstm.setInt(3, s.getId());
			
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
		}
	
	
	//to delete record in database
	public int delete(int id) {
		int res=0;
		String query="DELETE from students where id=?";
		try {
			PreparedStatement pstm=connection.prepareStatement(query);
			pstm.setInt(1, id);
			
			res=pstm.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
}
	