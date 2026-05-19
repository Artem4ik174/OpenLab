package com.openlab.backend.controller;

import com.openlab.backend.entity.Comment;
import com.openlab.backend.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @GetMapping("/{id}/replies")
    public List<Comment> getReplies(@PathVariable Long id) {
        return service.findReplies(id);
    }

    @PostMapping
    public ResponseEntity<Comment> create(@Valid @RequestBody CommentService.CreateCommentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{id}")
    public Comment update(@PathVariable Long id, @RequestParam String content) {
        return service.update(id, content);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
