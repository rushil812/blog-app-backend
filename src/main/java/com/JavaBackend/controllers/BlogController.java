package com.JavaBackend.controllers;

import com.JavaBackend.Services.BlogService;
import com.JavaBackend.entities.Blog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

//    @Autowired
    private BlogService blogService;

    @PostMapping
    public ResponseEntity createBlog(@RequestBody Blog blog) {
//        BlogService
        try {
           blogService.createBlog(blog);
           return new ResponseEntity( "Created the user with userId",HttpStatus.CREATED );
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public Blog getBlog(@PathVariable String id) {
        return blogService.getBlogById(id);
    }

    @GetMapping
    public List<Blog> getAllBlogs() {
        return blogService.getAllBlogs();
    }
}

