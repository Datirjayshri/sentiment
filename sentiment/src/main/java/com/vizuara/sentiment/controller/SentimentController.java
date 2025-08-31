package com.vizuara.sentiment.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/sentiment")
public class SentimentController {

    // In-memory storage for demo
    private final Map<Integer, String> history = new HashMap<>();
    private int idCounter = 1;

    // POST endpoint to analyze sentiment
    @PostMapping("/analyze")
    public Map<String, Object> analyzeSentiment(@RequestBody Map<String, String> payload) {
        String text = payload.get("text");
        String sentiment = getSentiment(text); // your dummy logic
        int id = idCounter++;
        history.put(id, sentiment);

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("text", text);
        response.put("sentiment", sentiment);
        return response;
    }

    // GET all history
    @GetMapping("/history")
    public Map<Integer, String> getHistory() {
        return history;
    }

    // GET history by ID
    @GetMapping("/history/{id}")
    public String getHistoryById(@PathVariable int id) {
        return history.getOrDefault(id, "Not found");
    }

    // DELETE history by ID
    @DeleteMapping("/history/{id}")
    public String deleteHistory(@PathVariable int id) {
        return history.remove(id) != null ? "Deleted" : "Not found";
    }

    // Dummy sentiment logic
    private String getSentiment(String text) {
        if (text.toLowerCase().contains("happy")) return "Positive";
        if (text.toLowerCase().contains("sad")) return "Negative";
        return "Neutral";
    }
}
