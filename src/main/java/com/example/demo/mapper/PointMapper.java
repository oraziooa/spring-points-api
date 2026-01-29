package com.example.demo.mapper;

import com.example.demo.dto.PointDTO;
import com.example.demo.model.Point;
import org.springframework.stereotype.Component;

@Component
public class PointMapper {

    public PointDTO toDTO(Point p) {
        if (p == null) return null;
        PointDTO dto = new PointDTO();
        dto.setX(p.getX());
        dto.setY(p.getY());
        return dto;
    }

    public Point toModel(PointDTO dto) {
        if (dto == null) return null;
        return new Point(dto.getX(), dto.getY());
    }
}
