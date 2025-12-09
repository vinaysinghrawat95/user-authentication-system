package com.vinay.UserTokenAuthSystem.repository;

import com.vinay.UserTokenAuthSystem.model.EmailVerify;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailVerifyRepository extends JpaRepository<EmailVerify, Integer> {

    EmailVerify findByEmailToken(String emailToken);
}
