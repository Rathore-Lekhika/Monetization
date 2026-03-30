package com.jsp.Monetization.Repository;

import com.jsp.Monetization.Entity.ExcerciseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface ExcerciseRepository extends JpaRepository<ExcerciseEntity, BigInteger> {
}
