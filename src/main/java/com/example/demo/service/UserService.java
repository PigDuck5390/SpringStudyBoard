package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.domain.User;
import com.example.demo.mapper.UserMapper;

@Service
public class UserService {
	private final UserMapper userMapper;
	
	public UserService(UserMapper userMapper) {
		this.userMapper = userMapper;
	}
	
	public User getUser(String id, String pw) {
		User user = userMapper.findId(id);
		if(user==null) {
			return null;
		}
		if(!user.getPw().equals(pw)) {
			return null;
		}
		return user;
	}
	public boolean UseId(String id) {
		return userMapper.findId(id) != null;
	}
	public void SignUp(User user) {
		if(UseId(user.getId())) {
			throw new IllegalStateException("ID already exists");
		}
		userMapper.UserRegist(user);
	}
}
