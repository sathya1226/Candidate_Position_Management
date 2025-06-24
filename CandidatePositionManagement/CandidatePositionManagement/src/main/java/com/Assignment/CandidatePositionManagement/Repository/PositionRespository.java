package com.Assignment.CandidatePositionManagement.Repository;

import com.Assignment.CandidatePositionManagement.Entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRespository extends JpaRepository<Position, Long> {
    boolean existsByPositionName(String positionName);
}
