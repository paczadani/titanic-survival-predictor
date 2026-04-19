package com.titanic.predictor.dto;

public class HealthResponse {

    private String springBootStatus;
    private String pythonServiceStatus;
    private boolean modelLoaded;

    public String getSpringBootStatus() { return springBootStatus; }
    public void setSpringBootStatus(String springBootStatus) { this.springBootStatus = springBootStatus; }

    public String getPythonServiceStatus() { return pythonServiceStatus; }
    public void setPythonServiceStatus(String pythonServiceStatus) { this.pythonServiceStatus = pythonServiceStatus; }

    public boolean isModelLoaded() { return modelLoaded; }
    public void setModelLoaded(boolean modelLoaded) { this.modelLoaded = modelLoaded; }
}
