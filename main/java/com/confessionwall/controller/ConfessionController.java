package com.confessionwall.controller;

import com.confessionwall.model.Confession;
import com.confessionwall.model.Comment;
import com.confessionwall.service.ConfessionService;
import com.confessionwall.service.CommentService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import java.nio.file.*;
import java.io.File;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/confessions")
@CrossOrigin(origins = "*")
public class ConfessionController {

    private final ConfessionService service;
    private final CommentService commentService;

    public ConfessionController(ConfessionService service,
                                CommentService commentService) {
        this.service = service;
        this.commentService = commentService;
    }

    // 📝 POST confession (TEXT + OPTIONAL MEDIA)
    @PostMapping(value = "/confess", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createConfession(
            @RequestPart("confession") Confession confession,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        try {
            // 🔹 DEFAULT VALUES (CRITICAL)
            confession.setStatus("PENDING");
            confession.setCreatedAt(LocalDateTime.now());

            // 🔥 THE MOST IMPORTANT LINE (BUG FIX)
            confession.setDeleted(false);

            // 🔹 MEDIA HANDLING
            if (file != null && !file.isEmpty()) {

                String uploadDir = "uploads/confessions/";
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                String originalFilename = file.getOriginalFilename();
                String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
                String uniqueName = UUID.randomUUID() + extension;

                Path filePath = Paths.get(uploadDir + uniqueName);
                Files.write(filePath, file.getBytes());

                // ✅ STORE FILE PATH
                confession.setMediaUrl(uploadDir + uniqueName);

                // ✅ STORE MEDIA TYPE
                if (file.getContentType() != null && file.getContentType().startsWith("video")) {
                    confession.setMediaType("VIDEO");
                } else {
                    confession.setMediaType("IMAGE");
                }
            }

            Confession saved = service.saveConfession(confession);
            return ResponseEntity.ok(saved);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while posting confession");
        }
    }

    // 📥 GET approved confessions (PUBLIC WALL)
    @GetMapping
    public Page<Confession> getApprovedConfessions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.getApprovedConfessions(page, size);
    }

    // ❤️ LIKE confession
    @PutMapping("/{id}/like")
    public Confession likeConfession(@PathVariable Long id) {
        return service.likeConfession(id);
    }

    // 💬 Add comment
    @PostMapping("/{id}/comments")
    public Comment addComment(@PathVariable Long id,
                              @RequestBody Map<String, String> body) {
        return commentService.addComment(id, body.get("content"));
    }

    // 💬 Get approved comments
    @GetMapping("/{id}/comments")
    public List<Comment> getComments(@PathVariable Long id) {
        return commentService.getApprovedComments(id);
    }
}
