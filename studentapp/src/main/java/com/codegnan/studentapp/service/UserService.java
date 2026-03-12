package com.codegnan.studentapp.service;

import com.codegnan.studentapp.dao.UserDAO;
import com.codegnan.studentapp.model.User;

public class UserService {

	public UserDAO dao = new UserDAO();

	public User login(String username, String password) {

		//call the validateUser method in DAO class
		return dao.validateUser(username, password);

	}
	
	
	 public boolean createUser(String username,String password){

	        return dao.saveUser(username,password);
	    }
	 
	 

}
