package com.vinay.UserTokenAuthSystem.repository;

import com.vinay.UserTokenAuthSystem.model.AuthToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthTokenRepository extends JpaRepository<AuthToken, Integer> {
}
