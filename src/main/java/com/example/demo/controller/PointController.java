package com.example.demo.controller;

import com.example.demo.dto.LineDTO;
import com.example.demo.dto.PointDTO;
import com.example.demo.mapper.LineMapper;
import com.example.demo.mapper.PointMapper;
import com.example.demo.model.Point;
import com.example.demo.service.PointService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

//per test su swagger http://localhost:8080/swagger-ui/index.html#/

@RestController
@RequestMapping("/api")
public class PointController {

    private final PointService pointService;
    private final PointMapper pointMapper;
    private final LineMapper lineMapper;
    public PointController(PointService pointService,
                           PointMapper pointMapper,
                           LineMapper lineMapper) {
        this.pointService = pointService;
        this.pointMapper = pointMapper;
        this.lineMapper = lineMapper;
    }

    @PostMapping("/point")
    public PointDTO addPoint(@Valid @RequestBody PointDTO dto) {
        return pointMapper.toDTO(
                pointService.addPoint(pointMapper.toModel(dto))
        );
    }

    @GetMapping("/space")
    public List<PointDTO> getAllPoints() {
        return pointService.getAllPoints()
                .stream()
                .map(pointMapper::toDTO)
                .toList();
    }

    @DeleteMapping("/space")
    public void clearSpace() {
        pointService.clearPoints();
    }

    @GetMapping("/lines/{n}")
    public List<LineDTO> getLines(@PathVariable @Min(value = 2, message = "valore minimo 2") int n) {
        return pointService.getLines(n)
                .stream()
                .map(lineMapper::toDTO)
                .toList();
    }
}



