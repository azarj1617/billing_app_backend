package com.webapp.java.controllers.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webapp.java.controllers.DAOModel.UserDao;
import com.webapp.java.controllers.DTOModels.User;
@Service
public class UserService {
	@Autowired
	UserDao userDao;

	public List<User> getAllUsers() {
		return userDao.getAllUsers();
	}
	
	public User getUserData(String username, String password) {
		return userDao.findByUserNameAndPassword(username,password);
	}
	
	public User validateUser(String username, String password) {
	        // returns user if username+password match, null otherwise
	        return userDao.findByUserNameAndPassword(username, password);
    }
}
