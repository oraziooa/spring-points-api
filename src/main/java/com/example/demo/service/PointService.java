package com.example.demo.service;

import com.example.demo.model.Line;
import com.example.demo.model.Point;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PointService {
    //uso Set<Point> cosi da evitare duplicati con l uso di Point.equals() e Point.hashCode()
    //e avere una migliore complessità nell'inserimento e ricerca
    private final Set<Point> points = new HashSet<>();

    public Point addPoint(Point point) {
        points.add(point);
        return point;
    }

    public List<Point> getAllPoints() {
        return new ArrayList<>(points);
    }

    public void clearPoints() {
        points.clear();
    }

    /**
     * Restituisce tutte le linee che contengono almeno n punti.
     */
    public List<Line> getLines(int n) {

        // uso Set per evitare duplicati automaticamente grazie a equals e hashCode di Line
        Set<Line> result = new HashSet<>();

        if (points.size() < n) return List.of();

        // trasformo in lista per poter usare gli indici nel doppio ciclo for
        List<Point> pointList = new ArrayList<>(points);

        for (int i = 0; i < pointList.size(); i++) {
            Point p1 = pointList.get(i);

            // per ogni p1 raggruppo per pendenza
            Map<String, Line> slopeMap = new HashMap<>();

            for (int j = i + 1; j < pointList.size(); j++) {

                Point p2 = pointList.get(j);

                String slope = calculateSlope(p1, p2);
                //se non esiste la linea la creo e aggiungo i 2 punti
                slopeMap.putIfAbsent(slope, new Line());
                slopeMap.get(slope).add(p1);
                slopeMap.get(slope).add(p2);
            }

            // prendo solo le linee con almeno n punti
            slopeMap.values()
                    .stream()
                    .filter(l -> l.size() >= n)
                    .forEach(result::add);
        }

        return new ArrayList<>(result);
    }

    private String calculateSlope(Point a, Point b) {
        double dx = b.getX() - a.getX();
        double dy = b.getY() - a.getY();
        if (dx == 0) return "V";
        return String.format("%.6f", dy / dx);
    }
}
