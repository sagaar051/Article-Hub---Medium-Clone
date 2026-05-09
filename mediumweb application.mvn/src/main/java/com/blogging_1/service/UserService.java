package com.blogging_1.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.blogging_1.model.UserModel;
import com.blogging_1.repository.UserRepository;

@Service
public class UserService {

	   @Autowired
	    private UserRepository userRepository;

    //UserService(UserController userController) {
    //    this.userController = userController;
   // }

	    public UserModel registerUser(String username, String password, String email, Long phoneNumber) {
	        UserModel user = new UserModel();
	        user.setUsername(username);
	        user.setPassword(password);
	        user.setEmail(email);
	        user.setPhoneNumber(phoneNumber);
	        return userRepository.save(user);
	    }

	    public Optional<UserModel> loginUser(String username, String password) {
	        Optional<UserModel> userOpt = userRepository.findByUsername(username);
	        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
	            return userOpt;
	        }
	        return Optional.empty();
	    }

	    public Optional<UserModel> getUserById(Long id) {
	        return userRepository.findById(id);
	        }
	    
	    public String deleteUser(Long id) {
	        if (!userRepository.existsById(id)) {
	            return "User with ID " + id + " does not exist.";
	        }

	        userRepository.deleteById(id);
	        return "User deleted successfully.";
	    }

}
