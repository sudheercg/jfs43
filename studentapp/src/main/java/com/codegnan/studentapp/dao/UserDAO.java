package com.codegnan.studentapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.codegnan.studentapp.model.User;
import com.codegnan.studentapp.util.DBUtil;

public class UserDAO {
	
	
	public boolean saveUser(String username,String password){

	    String sql = "insert into user(username,password) values(?,?)";

	    try(Connection con = DBUtil.getConnection();
	        PreparedStatement pst = con.prepareStatement(sql)){

	        pst.setString(1, username);
	        pst.setString(2, password);

	        int rows = pst.executeUpdate();

	        return rows > 0;

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return false;
	}

	public User validateUser(String username,  String password) {
		String sql = "select * from user where username =? and password =?";
		
		try(Connection con = DBUtil.getConnection();
			PreparedStatement pst = con.prepareStatement(sql);)
		{
			pst.setString(1,username);
			pst.setString(2, password);
	          try(ResultSet rs = pst.executeQuery();){
			   if(rs.next()){
				   User user = new User();
				   user.setId(rs.getInt("id"));
				   user.setUsername(rs.getString("username"));
				   user.setPassword(rs.getString("password"));
				   return user; 
			   }
		   }catch(SQLException e) {
				   e.printStackTrace();
		 }
	} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null; //invalid credentials
	
	}

}
