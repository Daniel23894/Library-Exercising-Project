package com.example.libraryexercisingproject.catalog.service;

import com.example.libraryexercisingproject.catalog.model.Edition;
import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.model.WorkType;
import com.example.libraryexercisingproject.catalog.repository.WorkRepository;
import com.example.libraryexercisingproject.common.EditionDto;
import com.example.libraryexercisingproject.common.Mapper;
import com.example.libraryexercisingproject.common.WorkDto;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WorkService {

    private final WorkRepository workRepository;
    private final Mapper mapper;

    public WorkService(WorkRepository workRepository, Mapper mapper){
        this.workRepository = workRepository;
        this.mapper = mapper;
    }

    /**
     * 1. Receive a DTO from the controller
     * 2. Convert DTO to entity using Mapper
     * 3. Perform repository operations
     * 4. Convert entity back to DTO using Mapper
     * 5. Return DTO to controller for it to be wrapped in ResponseEntity and sent to client
     **/

    public WorkDto createWork(WorkDto workDto){
        Work workEntity = mapper.toEntity(workDto);        // Convert DTO to entity
        Work savedWork = workRepository.save(workEntity);  // Save entity to the database
        return mapper.toDto(savedWork);                    // Convert saved entity back to DTO and return for ir to be wrapped in ResponseEntity and sent to client
    }

    public List<WorkDto>getAllWorks(){
        // Fetch all work entities from the database
        List<Work> workEntities = workRepository.findAll();

        // Prepare a list to hold the converted DTOs
        List<WorkDto> workDtos = new ArrayList<>();

        // Convert each entity to DTO and add to the list
        for (Work work : workEntities){
            WorkDto workDto = mapper.toDto(work);
            workDtos.add(workDto);
        }
        return workDtos;
    }

    public Optional<WorkDto> getWorkById(Long id) {
        // Fetch the work entity by ID
        Optional<Work> workEntity = workRepository.findById(id);

        // Convert the entity to DTO if present
        if(workEntity.isPresent()){
            WorkDto workDto = mapper.toDto(workEntity.get());
            return Optional.of(workDto); // Return the DTO wrapped in an Optional
        } else {

            // Return an empty Optional if the work is not found
            return Optional.empty();
        }
    }

    public Optional<WorkDto> updateWork(Long id, WorkDto workDto) {
        Optional<Work> workOpt = workRepository.findById(id);
        if (workOpt.isEmpty()) {
            return Optional.empty();
        }

        Work workToUpdate = workOpt.get();
        workToUpdate.setTitle(workDto.title());
        workToUpdate.setWorkType(WorkType.valueOf(workDto.workType()));
        workToUpdate.setDetails(workDto.details());
        workToUpdate.setAuthors(workDto.authors());
        workToUpdate.setSubjects(workDto.subjects());

        // Handle editions if needed
        List<Edition> editionList = new ArrayList<>();
        for (EditionDto editionDto : workDto.editions()) {
            Edition edition = mapper.toEntity(editionDto);
            edition.setWork(workToUpdate); // back-reference
            editionList.add(edition);
        }
        workToUpdate.setEditionList(editionList);

        Work saved = workRepository.save(workToUpdate);
        return Optional.of(mapper.toDto(saved));
    }

    @Transactional
    public Optional<WorkDto> deleteWork(Long id) {
        Optional<Work> workOpt = workRepository.findById(id);
        if (workOpt.isEmpty()) {
            return Optional.empty();
        }
        Work work = workOpt.get();
        WorkDto dto = mapper.toDto(work); // map while entity is still attached
        workRepository.delete(workOpt.get());
        return Optional.of(dto); // return deleted work as DTO
    }

    public Optional<List<WorkDto>> searchWorks(String title) {
        List<Work> works = workRepository.findByTitleContaining(title);
        List<WorkDto> dtos = new ArrayList<>();
        for (Work work : works) {
            dtos.add(mapper.toDto(work));
        }
        return Optional.of(dtos);
    }


}
