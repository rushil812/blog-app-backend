package com.JavaBackend.repositories;

import com.JavaBackend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface User_repo extends JpaRepository<User, Integer> {
}
