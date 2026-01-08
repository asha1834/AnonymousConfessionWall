package com.confessionwall.repository;

import com.confessionwall.model.Confession;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ConfessionRepository
        extends JpaRepository<Confession, Long> {

    // 🔹 ADMIN / INTERNAL USE (pending, approved list)
    List<Confession> findByStatusOrderByCreatedAtDesc(String status);

    // 🔥 PUBLIC WALL (hide deleted)
    Page<Confession> findByStatusAndDeletedFalse(
            String status,
            Pageable pageable
    );
    
    List<Confession> findByStatusAndDeletedFalseOrderByCreatedAtDesc(String status);

}
