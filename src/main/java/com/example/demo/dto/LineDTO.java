package com.example.demo.dto;

import java.util.HashSet;
import java.util.Set;

public class LineDTO {

    private Set<PointDTO> points = new HashSet<>();

    public Set<PointDTO> getPoints() {
        return points;
    }

    public void setPoints(Set<PointDTO> points) {
        this.points = points;
    }
}
