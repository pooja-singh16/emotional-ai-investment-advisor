package com.pooja.backend.service;

import org.springframework.stereotype.Service;

@Service
public class EmotionService {

    public String generateRecommendation(String emotion) {

        return switch (emotion.toLowerCase()) {
            case "fear" ->
                "Invest in Index Funds and Blue-chip Stocks";

            case "greed" ->
                "Diversify your portfolio and avoid overexposure";

            case "happy" ->
                "Consider Growth Stocks for higher returns";

            case "neutral" ->
                "Continue SIP and long-term investing";

            default ->
                "Maintain a balanced investment strategy";
        };
    }
}