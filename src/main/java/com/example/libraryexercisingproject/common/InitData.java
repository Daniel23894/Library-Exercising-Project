package com.example.libraryexercisingproject.common;

import com.example.libraryexercisingproject.catalog.model.Edition;
import com.example.libraryexercisingproject.catalog.model.Publisher;
import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.model.WorkType;
import com.example.libraryexercisingproject.catalog.repository.EditionRepository;
import com.example.libraryexercisingproject.catalog.repository.PublisherRepository;
import com.example.libraryexercisingproject.catalog.repository.WorkRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InitData implements CommandLineRunner {

    private final WorkRepository workRepository;
    private final EditionRepository editionRepository;
    private final PublisherRepository publisherRepository;

    public InitData(WorkRepository workRepository, EditionRepository editionRepository, PublisherRepository publisherRepository) {
        this.workRepository = workRepository;
        this.editionRepository = editionRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Publisher publisher = new Publisher(null, "Addison-Wesley", "Boston, MA", "info@addison-wesley.com");
        publisherRepository.save(publisher);

        Edition edition = new Edition(null, "3rd Edition", 2018, "Hardcover", publisher, null);
        editionRepository.save(edition);

        Work work = new Work(null, "Effective Java", WorkType.BOOK, "Best practices", "Joshua Bloch", "Java, Programming", List.of(edition));
        edition.setWork(work); // link back to the work
        workRepository.save(work);

    }
}
