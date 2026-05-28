package com.jupiter.gcash.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jupiter.gcash.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{ 
    // Declare the method here
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String email);
    

    // @Query(
    //     value = "SELECT * FROM APP_USERS JOIN APP_BALANCE ON APP_USERS.ID = APP_BALANCE.USER_ID;", 
    //     nativeQuery = true)
    // UserBalance findByUserBalanceId(Long id);
    
}

/**
SELECT * 
FROM APP_USERS 
JOIN APP_BALANCE ON APP_USERS.ID = APP_BALANCE.USER_ID; 
*/
