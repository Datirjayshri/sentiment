package com.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "analysis_result")
public class AnalysisResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=2000)
    private String text;

    @Column(nullable=false)
    private String sentiment; // POSITIVE / NEGATIVE / NEUTRAL

    @Column(nullable=false)
    private double score; // -1.0 .. +1.0

    @Column(name="created_at", nullable=false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public AnalysisResult() {}
    public AnalysisResult(String text, String sentiment, double score){
        this.text = text;
        this.sentiment = sentiment;
        this.score = score;
        this.createdAt = LocalDateTime.now();
    }
    // getters + setters
    // omitted for brevity; include standard getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public String getText(){return text;}
    public void setText(String text){this.text = text;}
    public String getSentiment(){return sentiment;}
    public void setSentiment(String sentiment){this.sentiment = sentiment;}
    public double getScore(){return score;}
    public void setScore(double score){this.score = score;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt = createdAt;}
}
