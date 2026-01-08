package com.confessionwall.service;

import com.confessionwall.model.Confession;
import com.confessionwall.repository.ConfessionRepository;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;


import java.util.List;

@Service
public class ConfessionService {

    private final ConfessionRepository repository;

    public ConfessionService(ConfessionRepository repository) {
        this.repository = repository;
    }

    // Submit confession
    public Confession saveConfession(Confession confession) {
        return repository.save(confession);
    }

    // Get approved confessions
    public List<Confession> getApprovedConfessions() {
        return repository.findByStatusAndDeletedFalseOrderByCreatedAtDesc("APPROVED");
    }



    // Like a confession
    public Confession likeConfession(Long id) {
        Confession confession = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Confession not found"));

        confession.setLikes(confession.getLikes() + 1);
        return repository.save(confession);
    }
    
 // Get pending confessions (admin)
    public List<Confession> getPendingConfessions() {
        return repository.findByStatusOrderByCreatedAtDesc("PENDING");
    }

    // Approve confession
    public Confession approveConfession(Long id) {
        Confession confession = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Confession not found"));

        confession.setStatus("APPROVED");
        return repository.save(confession);
    }

    // Reject confession
    public void rejectConfession(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Confession not found");
        }
        repository.deleteById(id);
    }
    
    public Page<Confession> getApprovedConfessions(int page, int size) {
        return repository.findByStatusAndDeletedFalse(
                "APPROVED",
                PageRequest.of(page, size, Sort.by("createdAt").descending())
        );
    }
    
    public void softDeleteConfession(Long id) {
        Confession confession = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Confession not found"));

        confession.setDeleted(true);
        repository.save(confession);
    }



}
