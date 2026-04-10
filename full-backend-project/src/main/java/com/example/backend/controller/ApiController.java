
package com.example.backend.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.backend.model.User;
import com.example.backend.model.Webinar;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.WebinarRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")

public class ApiController{

private final UserRepository userRepo;
private final WebinarRepository webinarRepo;

public ApiController(UserRepository userRepo,WebinarRepository webinarRepo){
this.userRepo=userRepo;
this.webinarRepo=webinarRepo;
}

@PostMapping("/register")
public User register(@RequestBody User user){
return userRepo.save(user);
}

@PostMapping("/login")
public String login(@RequestBody User user){

User existing=userRepo.findByEmail(user.getEmail());

if(existing!=null && existing.getPassword().equals(user.getPassword())){
return "Login successful";
}

return "Invalid credentials";
}

@PostMapping("/webinar")
public Webinar saveWebinar(@RequestBody Webinar webinar){
return webinarRepo.save(webinar);
}

@GetMapping("/webinars")
public List<Webinar> getWebinars(){
return webinarRepo.findAll();
}
}
