package com.vinay.UserTokenAuthSystem.service;

import com.vinay.UserTokenAuthSystem.dto.SignUpRequest;
import com.vinay.UserTokenAuthSystem.dto.UserResponse;
import com.vinay.UserTokenAuthSystem.model.Email_Verify;
import com.vinay.UserTokenAuthSystem.model.User;
import com.vinay.UserTokenAuthSystem.repository.EmailVerifyRepository;
import com.vinay.UserTokenAuthSystem.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final EmailVerifyRepository emailVerifyRepo;

    public String saveUser(SignUpRequest signUpRequest) {
        User user = new User();
        Email_Verify emailVerify = new Email_Verify();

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


        String randomToken = Long.toHexString(Double.doubleToLongBits(Math.random()));

        userRepo.save(user);
        emailVerify.setEmailToken(randomToken);
        emailVerify.setUser(user);
        emailVerifyRepo.save(emailVerify);

        return "Your email varification token is : "+ randomToken;
    }

    public UserResponse emailVarification(String emailToken) {

        Email_Verify emailFoundToken = emailVerifyRepo.findByEmailToken(emailToken);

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
}
