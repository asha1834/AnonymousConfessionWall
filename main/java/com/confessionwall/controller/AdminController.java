package com.confessionwall.controller;

import com.confessionwall.model.Admin;
import com.confessionwall.model.Comment;
import com.confessionwall.model.Confession;
import com.confessionwall.security.JwtUtil;
import com.confessionwall.service.AdminService;
import com.confessionwall.service.CommentService;
import com.confessionwall.service.ConfessionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;
    private final ConfessionService confessionService;
    private final CommentService commentService;
    private final JwtUtil jwtUtil;

    public AdminController(AdminService adminService,
                           ConfessionService confessionService,
                           CommentService commentService,
                           JwtUtil jwtUtil) {
        this.adminService = adminService;
        this.confessionService = confessionService;
        this.commentService = commentService;
        this.jwtUtil = jwtUtil;
    }

    // 🔐 ADMIN LOGIN → RETURNS JWT
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Admin admin) {

        boolean isValid = adminService.login(
                admin.getUsername(),
                admin.getPassword()
        );

        if (isValid) {
            String token = jwtUtil.generateToken(admin.getUsername());
            return ResponseEntity.ok(token);   // 🔥 THIS WAS MISSING
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid credentials");
    }


    // 📋 VIEW PENDING CONFESSIONS (JWT FILTER PROTECTS THIS)
    @GetMapping("/pending")
    public List<Confession> getPendingConfessions() {
        return confessionService.getPendingConfessions();
    }

    // ✅ APPROVE CONFESSION
    @PutMapping("/approve/{id}")
    public String approveConfession(@PathVariable Long id) {
        confessionService.approveConfession(id);
        return "Confession approved";
    }

    // ❌ REJECT CONFESSION
    @DeleteMapping("/reject/{id}")
    public String rejectConfession(@PathVariable Long id) {
        confessionService.rejectConfession(id);
        return "Confession rejected";
    }

    // 💬 VIEW PENDING COMMENTS
    @GetMapping("/comments/pending")
    public List<Comment> getPendingComments() {
        return commentService.getPendingComments();
    }

    // ✅ APPROVE COMMENT
    @PutMapping("/comments/approve/{id}")
    public String approveComment(@PathVariable Long id) {
        commentService.approveComment(id);
        return "Comment approved";
    }

    // ❌ REJECT COMMENT
    @DeleteMapping("/comments/reject/{id}")
    public String rejectComment(@PathVariable Long id) {
        commentService.rejectComment(id);
        return "Comment rejected";
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteConfession(@PathVariable Long id) {
        confessionService.softDeleteConfession(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/approved")
    public List<Confession> getApprovedConfessions() {
        return confessionService.getApprovedConfessions();
    }


}
