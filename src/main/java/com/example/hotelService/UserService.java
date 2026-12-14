package com.example.hotelService;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Model.User;
import com.example.dto.UserRequest;
import com.example.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository ;
	
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository ;
	}
	public void createUser(UserRequest userRequest) {
		
		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder() ;
		String enCodedPassword = bCryptPasswordEncoder.encode(userRequest.getPassword()) ;
		User user = new User() ;
		user.setUsername(userRequest.getUsername());
		user.setPassword(enCodedPassword);
		userRepository.save(user);
	}
	
	public List<User> getAllUsers(){
		return userRepository.findAll() ;
	}

}
