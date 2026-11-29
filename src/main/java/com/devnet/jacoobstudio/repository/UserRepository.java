package com.devnet.jacoobstudio.repository;

import com.devnet.jacoobstudio.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByemail(String email);
    UserDetails findByEmail(String email);
}
