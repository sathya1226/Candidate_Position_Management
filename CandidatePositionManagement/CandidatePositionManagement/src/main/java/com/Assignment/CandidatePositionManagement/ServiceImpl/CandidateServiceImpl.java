package com.Assignment.CandidatePositionManagement.ServiceImpl;

import com.Assignment.CandidatePositionManagement.DTO.CandidateDTO;
import com.Assignment.CandidatePositionManagement.Entity.Candidate;
import com.Assignment.CandidatePositionManagement.Entity.Position;
import com.Assignment.CandidatePositionManagement.Exception.GlobalExceptionHandler;
import com.Assignment.CandidatePositionManagement.Repository.CandidateRepository;
import com.Assignment.CandidatePositionManagement.Repository.PositionRespository;
import com.Assignment.CandidatePositionManagement.Service.CandidateService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    private final PositionRespository positionRespository;

    public CandidateServiceImpl(CandidateRepository candidateRepository, PositionRespository positionRespository) {
        this.candidateRepository = candidateRepository;
        this.positionRespository = positionRespository;
    }

    @Override
    public Candidate createCandidate(CandidateDTO dto) {
        if (!isValidEmail(dto.getEmail()) || candidateRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Invalid or duplicate email");
        }
        if (Period.between(dto.getDob(), LocalDate.now()).getYears() < 18) {
            throw new IllegalArgumentException("Candidate must be 18+");
        }

        List<Position> positions = positionRespository.findAllById(dto.getPositionsId());

        if (positions.size() != dto.getPositionsId().size()) {
            throw new IllegalArgumentException("One or more positions not found");
        }

        Candidate candidate = new Candidate();
        candidate.setName(dto.getName());
        candidate.setEmail(dto.getEmail());
        candidate.setDob(dto.getDob());
        candidate.setPositions(positions);

        return candidateRepository.save(candidate);
    }

    private boolean isValidEmail(@NotBlank(message = "Email is required") @Email(message = "Invalid email format") String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
    }

    @Override
    public Candidate updateCandidate(Long id, Candidate partialData) {
        Candidate existing = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        if (partialData.getName() != null) existing.setName(partialData.getName());
        if (partialData.getEmail() != null) existing.setEmail(partialData.getEmail());
        if (partialData.getDob() != null) existing.setDob(partialData.getDob());
        if (partialData.getPositions() != null) existing.setPositions(partialData.getPositions());

        return candidateRepository.save(existing);
    }

    @Override
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    @Override
    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
    }

    @Override
    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
