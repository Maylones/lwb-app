package com.libwiki.libwiki_backend.controller;

import com.libwiki.libwiki_backend.dto.CreateNoteRequest;
import com.libwiki.libwiki_backend.dto.NoteResponse;
import com.libwiki.libwiki_backend.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@Valid @RequestBody CreateNoteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody CreateNoteRequest request
    ) {
        return ResponseEntity.ok(noteService.update(id, request));
    }
}