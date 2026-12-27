package com.beca2026.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.beca2026.course.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
