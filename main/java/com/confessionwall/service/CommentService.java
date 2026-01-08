package com.confessionwall.service;

import com.confessionwall.model.Comment;
import com.confessionwall.model.Confession;
import com.confessionwall.repository.CommentRepository;
import com.confessionwall.repository.ConfessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final ConfessionRepository confessionRepository;

    public CommentService(CommentRepository commentRepository,
                          ConfessionRepository confessionRepository) {
        this.commentRepository = commentRepository;
        this.confessionRepository = confessionRepository;
    }

    // 🔹 Add new comment (PENDING by default)
    public Comment addComment(Long confessionId, String content) {
        Confession confession = confessionRepository.findById(confessionId)
                .orElseThrow(() -> new RuntimeException("Confession not found"));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setStatus("PENDING");
        comment.setConfession(confession);

        return commentRepository.save(comment);
    }

    // 🔹 Get approved comments for a confession
    public List<Comment> getApprovedComments(Long confessionId) {
        Confession confession = confessionRepository.findById(confessionId)
                .orElseThrow(() -> new RuntimeException("Confession not found"));

        return commentRepository.findByConfessionAndStatus(confession, "APPROVED");
    }
    
 // 🔹 Get all pending comments (admin)
    public List<Comment> getPendingComments() {
        return commentRepository.findByStatus("PENDING");
    }

    // 🔹 Approve a comment
    public void approveComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        comment.setStatus("APPROVED");
        commentRepository.save(comment);
    }

    // 🔹 Reject (delete) a comment
    public void rejectComment(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new RuntimeException("Comment not found");
        }
        commentRepository.deleteById(id);
    }

}
