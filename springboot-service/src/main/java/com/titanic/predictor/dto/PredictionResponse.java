package com.titanic.predictor.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PredictionResponse {

    private int survived;

    @JsonProperty("survival_probability")
    private double survivalProbability;

    @JsonProperty("died_probability")
    private double diedProbability;

    public int getSurvived() { return survived; }
    public void setSurvived(int survived) { this.survived = survived; }

    public double getSurvivalProbability() { return survivalProbability; }
    public void setSurvivalProbability(double survivalProbability) { this.survivalProbability = survivalProbability; }

    public double getDiedProbability() { return diedProbability; }
    public void setDiedProbability(double diedProbability) { this.diedProbability = diedProbability; }
}
