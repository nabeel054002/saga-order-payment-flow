package com.nbl.payment.repository;

import com.nbl.payment.entity.UserBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserBalanceRepository extends JpaRepository<UserBalance,Integer> {
}

// extends jparepo<entity, primary_key>
