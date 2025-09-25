package com.nbl.payment.repository;

import com.nbl.payment.entity.UserBalance;
import org.springframework.data.jpa.repository.JpaRepository;

// extends jparepo<entity, primary_key>
public interface UserBalanceRepository extends JpaRepository<UserBalance,Integer> {
}