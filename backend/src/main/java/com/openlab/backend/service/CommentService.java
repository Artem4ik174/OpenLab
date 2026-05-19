package com.openlab.backend.service;

import com.openlab.backend.entity.Comment;
import com.openlab.backend.entity.Post;
import com.openlab.backend.entity.User;
import com.openlab.backend.repository.CommentRepository;
import com.openlab.backend.repository.PostRepository;
import com.openlab.backend.repository.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CommentService {

    public record CreateCommentRequest(@NotBlank String content, Long authorId,
                                       Long postId, Long parentId) {}

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, UserRepository userRepository,
                          PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    public List<Comment> findByPost(Long postId) {
        return commentRepository.findByPostId(postId);
    }

    public List<Comment> findReplies(Long parentId) {
        return commentRepository.findByParentId(parentId);
    }

    public Comment findById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Comment с ID " + id + " не найден"));
    }

    public Comment create(CreateCommentRequest req) {
        Comment comment = new Comment();
        comment.setContent(req.content());

        if (req.authorId() != null) {
            User author = userRepository.findById(req.authorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "User с ID " + req.authorId() + " не найден"));
            comment.setAuthor(author);
        }

        if (req.postId() != null) {
            Post post = postRepository.findById(req.postId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Post с ID " + req.postId() + " не найден"));
            comment.setPost(post);
        }

        if (req.parentId() != null) {
            Comment parent = commentRepository.findById(req.parentId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Comment с ID " + req.parentId() + " не найден"));
            comment.setParent(parent);
        }

        return commentRepository.save(comment);
    }

    public Comment update(Long id, String content) {
        Comment comment = findById(id);
        comment.setContent(content);
        return commentRepository.save(comment);
    }

    public void delete(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Comment с ID " + id + " не найден");
        }
        commentRepository.deleteById(id);
    }
}
