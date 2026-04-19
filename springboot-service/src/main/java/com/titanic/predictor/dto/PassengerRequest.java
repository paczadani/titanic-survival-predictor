package com.titanic.predictor.dto;

import jakarta.validation.constraints.*;

public class PassengerRequest {

    @NotNull
    @Min(1) @Max(3)
    private Integer pclass;

    @NotNull
    @Pattern(regexp = "male|female", message = "sex must be 'male' or 'female'")
    private String sex;

    @NotNull
    @DecimalMin("0.0")
    private Double age;

    @NotNull
    @Min(0)
    private Integer sibsp;

    @NotNull
    @Min(0)
    private Integer parch;

    @NotNull
    @DecimalMin("0.0")
    private Double fare;

    @NotNull
    @Pattern(regexp = "[SCQ]", message = "embarked must be 'S', 'C', or 'Q'")
    private String embarked;

    // Getters and setters

    public Integer getPclass() { return pclass; }
    public void setPclass(Integer pclass) { this.pclass = pclass; }

    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }

    public Double getAge() { return age; }
    public void setAge(Double age) { this.age = age; }

    public Integer getSibsp() { return sibsp; }
    public void setSibsp(Integer sibsp) { this.sibsp = sibsp; }

    public Integer getParch() { return parch; }
    public void setParch(Integer parch) { this.parch = parch; }

    public Double getFare() { return fare; }
    public void setFare(Double fare) { this.fare = fare; }

    public String getEmbarked() { return embarked; }
    public void setEmbarked(String embarked) { this.embarked = embarked; }
}
