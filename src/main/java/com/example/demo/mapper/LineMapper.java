package com.example.demo.mapper;

import com.example.demo.dto.LineDTO;
import com.example.demo.dto.PointDTO;
import com.example.demo.model.Line;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class LineMapper {

    private final PointMapper pointMapper;

    public LineMapper(PointMapper pointMapper) {
        this.pointMapper = pointMapper;
    }

    public LineDTO toDTO(Line line) {
        LineDTO dto = new LineDTO();
        dto.setPoints(
                line.getPoints()
                        .stream()
                        .map(pointMapper::toDTO)
                        .collect(Collectors.toSet())
        );
        return dto;
    }
}
