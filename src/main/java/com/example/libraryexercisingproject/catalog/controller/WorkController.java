package com.example.libraryexercisingproject.catalog.controller;

import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.service.WorkService;
import com.example.libraryexercisingproject.common.WorkDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/works")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    // GET /api/works
    @GetMapping
    public List<WorkDto> getAllWorks() {
        return workService.getAllWorks();
    }

    // GET /api/works/{id}
    @GetMapping("/{id}")
    public ResponseEntity<WorkDto> getWorkById(@PathVariable Long id) {
        return workService.getWorkById(id)
                .map(dto -> ResponseEntity.ok(dto))       // 200 + body
                .orElse(ResponseEntity.notFound().build());       // 404
    }

    // POST /api/works
    @PostMapping
    public ResponseEntity<WorkDto> createWork(@RequestBody WorkDto workDto) {
        WorkDto created = workService.createWork(workDto);
        return ResponseEntity.status(201).body(created);          // 201 CREATED
    }

    // PUT /api/works/{id}
    @PutMapping("/{id}")
    public ResponseEntity<WorkDto> updateWork(@PathVariable Long id, @RequestBody WorkDto workDto) {
        return workService.updateWork(id, workDto)
                .map(ResponseEntity::ok)                          // 200 + updated work
                .orElse(ResponseEntity.notFound().build());       // 404 if not found
    }

    // DELETE /api/works/{id}
    /** <Void>build() to avoiding returning even an empty body due to noContent not supposing to have it **/
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWork(@PathVariable Long id) {
        return workService.deleteWork(id)
                .map(work -> ResponseEntity.noContent().<Void>build()) // 204 No Content
                .orElse(ResponseEntity.notFound().build());           // 404
    }


    // GET /api/works/search?title=...
    @GetMapping("/search")
    public ResponseEntity<List<WorkDto>> searchWorks(@RequestParam String title) {
        return workService.searchWorks(title)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
