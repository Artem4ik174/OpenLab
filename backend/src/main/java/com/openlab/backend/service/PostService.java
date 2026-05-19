package com.openlab.backend.service;

import com.openlab.backend.entity.Category;
import com.openlab.backend.entity.Post;
import com.openlab.backend.entity.User;
import com.openlab.backend.repository.CategoryRepository;
import com.openlab.backend.repository.PostRepository;
import com.openlab.backend.repository.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class PostService {

    public record CreatePostRequest(@NotBlank String title, String content,
                                    Long authorId, Set<Long> categoryIds, Integer status) {}

    public record UpdatePostRequest(@NotBlank String title, String content,
                                    Set<Long> categoryIds, Integer status) {}

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository,
                       CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Post с ID " + id + " не найден"));
    }

    public List<Post> findByAuthor(Long authorId) {
        return postRepository.findByAuthorId(authorId);
    }

    public Post create(CreatePostRequest req) {
        Post post = new Post();
        post.setTitle(req.title());
        post.setContent(req.content());
        post.setStatus(req.status() != null ? req.status() : 0);

        if (req.authorId() != null) {
            User author = userRepository.findById(req.authorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "User с ID " + req.authorId() + " не найден"));
            post.setAuthor(author);
        }

        post.setCategories(resolveCategories(req.categoryIds()));
        return postRepository.save(post);
    }

    public Post update(Long id, UpdatePostRequest req) {
        Post post = findById(id);
        post.setTitle(req.title());
        post.setContent(req.content());
        if (req.status() != null) post.setStatus(req.status());
        post.setCategories(resolveCategories(req.categoryIds()));
        return postRepository.save(post);
    }

    public void delete(Long id) {
        if (!postRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Post с ID " + id + " не найден");
        }
        postRepository.deleteById(id);
    }

    private Set<Category> resolveCategories(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) return new HashSet<>();
        return new HashSet<>(categoryRepository.findAllById(ids));
    }
}
