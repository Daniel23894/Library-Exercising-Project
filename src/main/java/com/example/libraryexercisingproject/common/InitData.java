package com.example.libraryexercisingproject.common;

import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.model.WorkType;
import com.example.libraryexercisingproject.catalog.repository.WorkRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitData implements CommandLineRunner {

    private final WorkRepository workRepository;

    public InitData(WorkRepository workRepository) {
        this.workRepository = workRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Work w1 = new Work(null, "Java Basics", WorkType.BOOK, "Learn Java", "John Doe", "Programming");
        Work w2 = new Work(null, "Spring in Action", WorkType.BOOK, "Spring Boot Guide", "Craig Walls", "Frameworks");
        Work w3 = new Work(null, "Modern Web", WorkType.ARTICLE, "Web Technologies", "Jane Smith", "Web");

        workRepository.save(w1);
        workRepository.save(w2);
        workRepository.save(w3);
    }
}
