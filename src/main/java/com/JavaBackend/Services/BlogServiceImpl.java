package com.JavaBackend.Services;

import com.JavaBackend.entities.Blog;
import com.JavaBackend.repositories.BlogRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class BlogServiceImpl implements BlogService {

    @Autowired
    private BlogRepository blogRepository;

    @Override
    public Blog createBlog(Blog blog) {
        Blog b = new Blog();
        try {
            blog.setId(UUID.randomUUID().toString());
            b = blogRepository.save(blog);
        } catch (Exception e) {
            log.error("Unable to save blog %s", e.getMessage());
            throw  new RuntimeException("Unable to save blog in the db");
        }
        return b;
    }

    @Override
    public Blog getBlogById(String id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Blog not found"));
    }

    @Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }
}
