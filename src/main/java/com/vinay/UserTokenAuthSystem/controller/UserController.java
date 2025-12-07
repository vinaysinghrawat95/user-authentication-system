package com.vinay.UserTokenAuthSystem.controller;

import com.vinay.UserTokenAuthSystem.dto.SignUpRequest;
import com.vinay.UserTokenAuthSystem.dto.UserResponse;
import com.vinay.UserTokenAuthSystem.service.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping("/home")
    public String greet(){
        return "Welcome to Vinay!";
    }

    @PostMapping("/signup")
    ResponseEntity<String> saveUser(@RequestBody SignUpRequest signUpRequest){
        return new ResponseEntity<>(service.saveUser(signUpRequest), HttpStatus.CREATED);
    }

    @GetMapping("/email-verify/{emailToken}")
    ResponseEntity<UserResponse> emailVerification(@PathVariable String emailToken){
        return new ResponseEntity<>(service.emailVarification(emailToken), HttpStatus.ACCEPTED);
    }

}
