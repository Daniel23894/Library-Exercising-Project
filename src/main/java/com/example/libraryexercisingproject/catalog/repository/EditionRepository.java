package com.example.libraryexercisingproject.catalog.repository;

import com.example.libraryexercisingproject.catalog.model.Edition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EditionRepository extends JpaRepository <Edition, Long> {
}
