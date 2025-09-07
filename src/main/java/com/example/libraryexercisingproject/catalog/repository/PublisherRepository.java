package com.example.libraryexercisingproject.catalog.repository;

import com.example.libraryexercisingproject.catalog.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.concurrent.Flow;

public interface PublisherRepository extends JpaRepository <Publisher, Long> {
}
