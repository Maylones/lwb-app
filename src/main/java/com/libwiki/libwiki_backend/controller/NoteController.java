package com.libwiki.libwiki_backend.controller;

import com.libwiki.libwiki_backend.dto.CreateNoteRequest;
import com.libwiki.libwiki_backend.dto.NoteResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@Valid @RequestBody CreateNoteRequest request) {
        NoteResponse response = new NoteResponse(
                1L,
                request.title(),
                request.body(),
                request.files(),
                request.tags(),
                request.author(),
                request.reviewDate(),
                LocalDate.now()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody CreateNoteRequest request
    ) {
        NoteResponse response = new NoteResponse(
                id,
                request.title(),
                request.body(),
                request.files(),
                request.tags(),
                request.author(),
                request.reviewDate(),
                LocalDate.now()
        );
        return ResponseEntity.ok(response);
    }
}