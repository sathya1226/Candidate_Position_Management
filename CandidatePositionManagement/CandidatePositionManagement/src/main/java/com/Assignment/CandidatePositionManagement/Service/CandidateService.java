package com.Assignment.CandidatePositionManagement.Service;

import com.Assignment.CandidatePositionManagement.DTO.CandidateDTO;
import com.Assignment.CandidatePositionManagement.Entity.Candidate;

import java.util.List;

public interface CandidateService {
    Candidate createCandidate(CandidateDTO dto);

    Candidate updateCandidate(Long id, Candidate partialData);

    List<Candidate> getAllCandidates();

    Candidate getCandidateById(Long id);

    void deleteCandidate(Long id);
}
