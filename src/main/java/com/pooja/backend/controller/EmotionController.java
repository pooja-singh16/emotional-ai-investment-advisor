package com.pooja.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pooja.backend.model.EmotionRecord;
import com.pooja.backend.repository.EmotionRepository;
import com.pooja.backend.service.EmotionService;

@RestController
@RequestMapping("/api/emotions")
public class EmotionController {

    private final EmotionRepository emotionRepository;
    private final EmotionService emotionService;

    public EmotionController(
            EmotionRepository emotionRepository,
            EmotionService emotionService) {

        this.emotionRepository = emotionRepository;
        this.emotionService = emotionService;
    }

    @PostMapping
    public EmotionRecord saveEmotion(@RequestBody EmotionRecord emotion) {

        String recommendation =
                emotionService.generateRecommendation(emotion.getEmotion());

        emotion.setRecommendation(recommendation);

        return emotionRepository.save(emotion);
    }

    @GetMapping
    public List<EmotionRecord> getAllEmotions() {
        return emotionRepository.findAll();
    }

    @GetMapping("/test/{emotion}")
    public String testRecommendation(@PathVariable String emotion) {
        return emotionService.generateRecommendation(emotion);
    }
}