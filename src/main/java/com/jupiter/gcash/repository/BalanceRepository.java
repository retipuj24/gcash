package com.jupiter.gcash.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jupiter.gcash.model.Balance;

import jakarta.transaction.Transactional;

@Repository
public interface BalanceRepository extends JpaRepository<Balance, Long>{ 
    Balance findByUserId(Long userId);

    @Modifying
    @Transactional
    @Query(value = "UPDATE balance SET amount = :amount WHERE userId = :userId", nativeQuery = true)
    int updateStatusNative(@Param("status") BigDecimal amount, @Param("userId") Long userId);

    /**
     * SELECT * FROM APP_USERS, APP_BALANCE WHERE LOWER(APP_USERS.EMAIL) = LOWER('retipuj24@gmail.com') AND APP_USERS.ID=APP_BALANCE.USER_ID;
     */
      
}
