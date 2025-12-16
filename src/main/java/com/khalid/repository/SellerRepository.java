package com.khalid.repository;

import com.khalid.domain.AccountStatus;
import com.khalid.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository extends JpaRepository<Seller, Long> {
    Seller findByEmail(String email);
    List<Seller> findSByAccountStatus(AccountStatus status);
}
