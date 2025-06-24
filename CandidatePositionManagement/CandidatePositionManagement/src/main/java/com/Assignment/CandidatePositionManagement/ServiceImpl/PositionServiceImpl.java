package com.Assignment.CandidatePositionManagement.ServiceImpl;

import com.Assignment.CandidatePositionManagement.DTO.PositionDTO;
import com.Assignment.CandidatePositionManagement.Entity.Position;
import com.Assignment.CandidatePositionManagement.Exception.GlobalExceptionHandler;
import com.Assignment.CandidatePositionManagement.Repository.PositionRespository;
import com.Assignment.CandidatePositionManagement.Service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {

    private final PositionRespository positionRespository;

    public PositionServiceImpl(PositionRespository positionRespository) {
        this.positionRespository = positionRespository;
    }

    @Override
    public Position createPosition(PositionDTO dto) {
        if (dto.getPositionName() == null || dto.getPositionName().length() > 50) {
            throw new IllegalArgumentException("Invalid position name");
        }

        if (positionRespository.existsByPositionName(dto.getPositionName())) {
            throw new IllegalArgumentException("Position already exists");
        }

        Position position = new Position();
        position.setPositionName(dto.getPositionName());

        return positionRespository.save(position);
    }

    @Override
    public List<Position> getAllPositions() {
        return positionRespository.findAll();
    }

    @Override
    public Position getPositionById(Long id) {
        return positionRespository.findById(id)
                .orElseThrow(() -> new RuntimeException("Position not found"));
    }

    @Override
    public void deletePosition(Long id) {
        positionRespository.deleteById(id);

    }
}
