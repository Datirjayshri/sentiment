package com.vizuara.sentiment.service;

import com.vizuara.sentiment.model.AnalysisResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SentimentAnalysisService {

    private final List<AnalysisResult> history = new ArrayList<>();
    private long idCounter = 1;

    // Analyze text and save result
    public AnalysisResult analyzeAndSave(String text) {
        String sentiment = text.toLowerCase().contains("good") ? "Positive" : "Negative";
        double score = sentiment.equals("Positive") ? 0.9 : 0.1;

        AnalysisResult result = new AnalysisResult(idCounter++, sentiment, score, text);
        history.add(result);
        return result;
    }

    // Return last N results
    public List<AnalysisResult> getHistory(int limit) {
        int size = history.size();
        int fromIndex = Math.max(0, size - limit);
        return history.subList(fromIndex, size);
    }
}
