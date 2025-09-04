package com.example.VisitorMangment4.repository;

// src/main/java/com/example/visitor/repository/VisitorRepository.java


import com.example.VisitorMangment4.model.Visitor;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface VisitorRepository extends MongoRepository<Visitor, String> {
}
