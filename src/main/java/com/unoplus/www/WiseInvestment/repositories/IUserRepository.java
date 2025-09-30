package com.unoplus.www.WiseInvestment.repositories;

import org.springframework.stereotype.Repository;
import com.unoplus.www.WiseInvestment.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

@Repository
public interface IUserRepository extends JpaRepository<User, UUID> {}
