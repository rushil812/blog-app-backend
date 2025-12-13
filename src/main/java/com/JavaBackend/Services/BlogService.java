package com.JavaBackend.Services;

import com.JavaBackend.entities.Blog;
import java.util.List;

public interface BlogService {

    Blog createBlog(Blog blog);
    Blog getBlogById(String id);
    List<Blog> getAllBlogs();
}

