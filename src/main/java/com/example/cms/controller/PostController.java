package com.example.cms.controller;

import com.example.cms.model.Post;
import com.example.cms.service.PostService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin("*")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public Post create(@RequestBody Post post) {
        return service.save(post);
    }

    @GetMapping("/pending")
    public List<Post> getPending() {
        return service.getPending();
    }

    @PutMapping("/approve/{id}")
    public Post approve(@PathVariable Long id) {
        return service.approve(id);
    }
}