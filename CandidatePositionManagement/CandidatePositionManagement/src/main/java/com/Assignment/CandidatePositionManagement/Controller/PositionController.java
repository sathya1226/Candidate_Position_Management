package com.Assignment.CandidatePositionManagement.Controller;

import com.Assignment.CandidatePositionManagement.DTO.PositionDTO;
import com.Assignment.CandidatePositionManagement.Entity.Position;
import com.Assignment.CandidatePositionManagement.Service.PositionService;
import com.Assignment.CandidatePositionManagement.ServiceImpl.PositionServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/positions")
public class PositionController {

    @Autowired
    private PositionService positionService;

    @PostMapping
    public ResponseEntity<Position> createPosition(@Valid @RequestBody PositionDTO dto) {
        Position created = positionService.createPosition(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<Position>> getAllPositions() {
        return ResponseEntity.ok(positionService.getAllPositions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Position> getPositionById(@PathVariable Long id) {
        return ResponseEntity.ok(positionService.getPositionById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePosition(@PathVariable Long id) {
        positionService.deletePosition(id);
        return ResponseEntity.noContent().build();
    }
}

