package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.domain.User;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
		this.userService = userService;
	}
	@GetMapping("/")
	public String Main() {
		return "Main";
	}
	@GetMapping("/login")
	public String Login() {
		return "Login";
	}
	@PostMapping("/login")
	public String UserLogin(User user, HttpSession session) {
	    User userLogined = userService.getUser(user.getId(), user.getPw());
	    if (userLogined == null) {
	        return "redirect:/login?error";
	    }
	    session.setAttribute("user", userLogined);
	    return "redirect:/board/list";
	}
	
	@GetMapping("/regist")
	public String Regist() {
		return "SignUp";
	}
	@PostMapping("/regist")
	public String UserSignUP(User user) {
		try {
			userService.SignUp(user);
			return "redirect:/login";
		}catch(IllegalStateException e) {
			return "redirect:/regist?error";
		}	
	}
	@GetMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate(); 
	    return "redirect:/login";
	}
}
