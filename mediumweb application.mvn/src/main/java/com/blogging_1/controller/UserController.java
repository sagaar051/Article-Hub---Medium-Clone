package com.blogging_1.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.blogging_1.model.UserModel;
import com.blogging_1.service.UserService;

import jakarta.servlet.http.HttpSession;
@Controller
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;
	
	 @GetMapping("/register")
	    public String showRegister() {
	        return "register";
	    }


	@PostMapping("/register")
	public String register(@RequestParam String username, @RequestParam String password, @RequestParam String email, @RequestParam Long phoneNumber) {
	    userService.registerUser(username, password, email, phoneNumber);
	    return "redirect:/users/login";
	}
	
	 @GetMapping("/login")
	    public String showLogin() {
	        return "login";
	    }

//	@PostMapping("/login")
//	public String login(@RequestParam String username, @RequestParam String password, Model model) {
//	    return userService.loginUser(username, password)
//	            .map(user -> {
//	                model.addAttribute("user", user);
//	                return "redirect:/articles/create";
//	            })
//	            .orElseGet(() -> {
//	                model.addAttribute("error", "Invalid credentials");
//	                return "login";
//	            });
//
//         }
	 
	 @PostMapping("/login")
	 public String login(@RequestParam String username,
	                     @RequestParam String password,
	                     HttpSession session,
	                     Model model) {

	     Optional<UserModel> userOptional = userService.loginUser(username, password);

	     if (userOptional.isPresent()) {
	         UserModel user = userOptional.get();

	         session.setAttribute("loggedUser", user);

	         System.out.println("User logged in: " + user.getUsername());

	         return "redirect:/articles/create"; // or your home page
	     } else {
	         model.addAttribute("error", "Invalid username or password");
	         return "login";
	     }
	 }




	@GetMapping("/delete")
	public String deleteUser()
	{
		return "delete";
	}
	@PostMapping("/delete")
	public String deleteUser(@RequestParam Long id) {
		System.out.println("delete successfull");
	    String message = userService.deleteUser(id);
	    System.out.println(message);
	    return "redirect:/users/register";
	}
	
	


}
