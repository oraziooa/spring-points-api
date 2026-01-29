package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public class PointDTO {
    @NotNull(message = "x non può essere null")
    private Double x;
    @NotNull(message = "y non può essere null")
    private Double y;

    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }
}
