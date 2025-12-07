package com.vinay.UserTokenAuthSystem.repository;

import com.vinay.UserTokenAuthSystem.model.Email_Verify;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailVerifyRepository extends JpaRepository<Email_Verify, Integer> {

    Email_Verify findByEmailToken(String emailToken);
}
