package com.example.libraryexercisingproject.catalog.controller;

import com.example.libraryexercisingproject.catalog.model.Work;
import com.example.libraryexercisingproject.catalog.service.WorkService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/works")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    // GET /api/works
    @GetMapping
    public ResponseEntity<List<Work>> getAllWorks() {
        return ResponseEntity.ok(workService.getAllWorks());
    }

    // GET /api/works/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Work> getWorkById(@PathVariable Long id) {
        return workService.getWorkById(id)
                .map(ResponseEntity::ok)                          // 200 + body
                .orElse(ResponseEntity.notFound().build());       // 404
    }

    // POST /api/works
    @PostMapping
    public ResponseEntity<Work> createWork(@RequestBody Work work) {
        Work created = workService.createWork(work);
        return ResponseEntity.status(201).body(created);          // 201 CREATED
    }

    // PUT /api/works/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Work> updateWork(@PathVariable Long id, @RequestBody Work work) {
        return workService.updateWork(id, work)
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
    public ResponseEntity<List<Work>> searchWorks(@RequestParam String title) {
        return workService.searchWorks(title)
                .map(work -> ResponseEntity.ok(work))                          // 200 + results
                .orElse(ResponseEntity.notFound().build());       // 404 if none found
    }
}
