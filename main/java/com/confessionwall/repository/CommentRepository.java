package com.confessionwall.repository;

import com.confessionwall.model.Comment;
import com.confessionwall.model.Confession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // 🔹 For public view (approved comments only)
    List<Comment> findByConfessionAndStatus(Confession confession, String status);

    // 🔹 For admin moderation
    List<Comment> findByStatus(String status);
}
