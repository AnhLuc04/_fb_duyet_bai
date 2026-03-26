package com.example.cms.service;

import com.example.cms.model.Post;
import com.example.cms.repository.PostRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {

    private final PostRepository repo;

    public PostService(PostRepository repo) {
        this.repo = repo;
    }

    public Post save(Post post) {
        return repo.save(post);
    }

    public List<Post> getPending() {
        return repo.findByStatus("PENDING");
    }

    public Post approve(Long id) {
        Post p = repo.findById(id).orElseThrow();
        p.setStatus("APPROVED");
        return repo.save(p);
    }
}