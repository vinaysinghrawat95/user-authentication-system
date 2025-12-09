package com.vinay.UserTokenAuthSystem.service;

import com.vinay.UserTokenAuthSystem.dto.*;
import com.vinay.UserTokenAuthSystem.model.AuthToken;
import com.vinay.UserTokenAuthSystem.model.EmailVerify;
import com.vinay.UserTokenAuthSystem.model.User;
import com.vinay.UserTokenAuthSystem.repository.AuthTokenRepository;
import com.vinay.UserTokenAuthSystem.repository.EmailVerifyRepository;
import com.vinay.UserTokenAuthSystem.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final EmailVerifyRepository emailVerifyRepo;
    private final AuthTokenRepository authTokenRepo;

    public EmailResponse saveUser(SignUpRequest signUpRequest) {
        User user = new User();
        EmailVerify emailVerify = new EmailVerify();

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        User existingUser = userRepo.findByEmailId(signUpRequest.getEmailId());

        if(signUpRequest.getEmailId().matches(emailRegex)) {
            if(existingUser != null){
                throw new RuntimeException("This email is already exist.");
            }
            user.setEmailId(signUpRequest.getEmailId());
            user.setPassword(signUpRequest.getPassword());
        }else{
            throw new RuntimeException("Please enter a valid email");
        }


        String randomToken = UUID.randomUUID().toString();

        userRepo.save(user);
        emailVerify.setEmailToken(randomToken);
        emailVerify.setUser(user);
        emailVerifyRepo.save(emailVerify);

        return new EmailResponse(randomToken);
    }

    @Transactional
    public UserResponse emailVerification(String emailToken) {

        EmailVerify emailFoundToken = emailVerifyRepo.findByEmailToken(emailToken);

        if(emailFoundToken == null || emailFoundToken.isUsed()){
            throw new RuntimeException("Unauthorized User Or Email Token is already used.");
        }

        User user = emailFoundToken.getUser();
        user.setActive(true);
        userRepo.save(user);

        emailFoundToken.setUsed(true);
        emailVerifyRepo.save(emailFoundToken);


        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmailId(user.getEmailId());
        userResponse.setActive(user.isActive());

        return userResponse;
    }

    public LoginResponse authService(LoginRequest loginRequest) {
        User foundUser = userRepo.findByEmailId(loginRequest.getEmailId());
        if(foundUser == null){
            throw new RuntimeException("Invalid email or Password!");
        }
        if(!foundUser.isActive()){
            throw new RuntimeException("Please verify your email.");
        }
        if(!loginRequest.getPassword().equals(foundUser.getPassword())){
            throw new RuntimeException("Invalid email or Password!");
        }
        else{
            String randomAuthToken = UUID.randomUUID().toString();
            AuthToken authToken = new AuthToken();
            authToken.setAuthToken(randomAuthToken);
            authToken.setUser(foundUser);
            authTokenRepo.save(authToken);

            return new LoginResponse(randomAuthToken,"Login Successful" );
        }
    }
}
