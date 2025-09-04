package com.example.libraryexercisingproject.catalog.repository;

import com.example.libraryexercisingproject.catalog.model.Work;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkRepository extends JpaRepository <Work, Long> {
    public List<Work> findByTitleContaining(String title);
}
