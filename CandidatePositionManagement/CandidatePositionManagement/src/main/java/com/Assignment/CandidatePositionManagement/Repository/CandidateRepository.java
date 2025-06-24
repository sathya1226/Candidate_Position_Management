package com.Assignment.CandidatePositionManagement.Repository;

import com.Assignment.CandidatePositionManagement.Entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    boolean existsByEmail(String email);
}
