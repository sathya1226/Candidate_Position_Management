package com.Assignment.CandidatePositionManagement.Controller;

import com.Assignment.CandidatePositionManagement.DTO.CandidateDTO;
import com.Assignment.CandidatePositionManagement.Entity.Candidate;
import com.Assignment.CandidatePositionManagement.Service.CandidateService;
import com.Assignment.CandidatePositionManagement.ServiceImpl.CandidateServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(@Valid @RequestBody CandidateDTO dto) {
        Candidate created = candidateService.createCandidate(dto);
        return ResponseEntity.ok(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id,
                                                     @RequestBody Candidate partialData) {
        Candidate updated = candidateService.updateCandidate(id, partialData);
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id) {
        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }
}

