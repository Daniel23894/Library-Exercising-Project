package com.example.libraryexercisingproject.catalog.service;

import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.repository.WorkRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WorkService {

    private final WorkRepository workRepository;

    public WorkService(WorkRepository workRepository){
        this.workRepository = workRepository;
    }

    public Work createWork(Work work){
        return workRepository.save(work);
    }

    public List<Work>getAllWorks(){
        return workRepository.findAll();
    }

    public Optional<Work> getWorkById(Long id) {
        return workRepository.findById(id);
    }

    public Optional<Work> updateWork(Long id, Work work) {
        return workRepository.findById(id)
                .map(workThatNeedsUpdate ->{
                    workThatNeedsUpdate.setTitle(work.getTitle());
                    workThatNeedsUpdate.setWorkType(work.getWorkType());
                    workThatNeedsUpdate.setDetails(work.getDetails());
                    workThatNeedsUpdate.setAuthors(work.getAuthors());
                    workThatNeedsUpdate.setSubjects(work.getSubjects());

                    return workRepository.save(workThatNeedsUpdate);
                });
    }

    public Optional<Work> deleteWork(Long id){
        return workRepository.findById(id)
                .map(workToDelete -> {
                    workRepository.delete(workToDelete);
                    return workToDelete;
                });
    }

    public Optional <List<Work>> searchWorks(String title){
        List<Work> listOfWorks = workRepository.findByTitleContaining(title);
        return listOfWorks.isEmpty() ? Optional.empty() : Optional.of(listOfWorks);
    }

}
