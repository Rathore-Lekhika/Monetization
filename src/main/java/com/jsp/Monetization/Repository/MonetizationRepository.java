package com.jsp.Monetization.Repository;

import com.jsp.Monetization.Entity.MonetizationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface MonetizationRepository extends JpaRepository<MonetizationEntity, BigInteger> {
}
