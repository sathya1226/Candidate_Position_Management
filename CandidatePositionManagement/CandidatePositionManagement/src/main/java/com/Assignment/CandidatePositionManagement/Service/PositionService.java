package com.Assignment.CandidatePositionManagement.Service;

import com.Assignment.CandidatePositionManagement.DTO.PositionDTO;
import com.Assignment.CandidatePositionManagement.Entity.Position;

import java.util.List;

public interface PositionService {

    Position createPosition(PositionDTO dto);

    List<Position> getAllPositions();

    Position getPositionById(Long id);

    void deletePosition(Long id);
}
