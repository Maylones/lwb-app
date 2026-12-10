package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.CreateNoteRequest;
import com.libwiki.libwiki_backend.dto.NoteResponse;
import com.libwiki.libwiki_backend.exception.ResourceNotFoundException;
import com.libwiki.libwiki_backend.entity.ManualNote;
import com.libwiki.libwiki_backend.repository.ManualNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class NoteService {

    private final ManualNoteRepository manualNoteRepository;

    public NoteService(ManualNoteRepository manualNoteRepository) {
        this.manualNoteRepository = manualNoteRepository;
    }

    @Transactional
    public NoteResponse create(CreateNoteRequest request) {
        ManualNote note = new ManualNote();
        applyRequestToEntity(request, note);

        ManualNote saved = manualNoteRepository.save(note);
        return toResponse(saved);
    }

    @Transactional
    public NoteResponse update(Long id, CreateNoteRequest request) {
        ManualNote note = manualNoteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Anotação não encontrada com id: " + id));

        applyRequestToEntity(request, note);

        ManualNote updated = manualNoteRepository.save(note);
        return toResponse(updated);
    }

    private void applyRequestToEntity(CreateNoteRequest request, ManualNote note) {
        note.setTitle(request.title());
        note.setBody(request.body());
        note.setAuthor(request.author());
        note.setReviewDate(request.reviewDate());
        note.setFiles(request.files() != null ? new HashSet<>(request.files()) : new HashSet<>());
        note.setTags(request.tags() != null ? new HashSet<>(request.tags()) : new HashSet<>());
    }

    private NoteResponse toResponse(ManualNote note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getBody(),
                new ArrayList<>(note.getFiles()),
                new ArrayList<>(note.getTags()),
                note.getAuthor(),
                note.getReviewDate(),
                note.getCreatedAt() != null ? note.getCreatedAt().toLocalDate() : null
        );
    }
}