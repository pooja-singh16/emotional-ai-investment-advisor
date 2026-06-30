package com.pooja.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pooja.backend.model.EmotionRecord;

public interface EmotionRepository extends JpaRepository<EmotionRecord, Long> {
}