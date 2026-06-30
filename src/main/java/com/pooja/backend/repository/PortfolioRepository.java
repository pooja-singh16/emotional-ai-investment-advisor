package com.pooja.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pooja.backend.model.Portfolio;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
}