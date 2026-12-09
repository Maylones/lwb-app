package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.CreateNoteRequest;
import com.libwiki.libwiki_backend.dto.NoteResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NoteService {

    private final AtomicLong mockIdGenerator = new AtomicLong(100L);

    public NoteResponse create(CreateNoteRequest request) {
        // TODO: persistir via ManualNoteRepository e retornar o registro salvo
        return new NoteResponse(
                mockIdGenerator.incrementAndGet(),
                request.title(),
                request.body(),
                request.files(),
                request.tags(),
                request.author(),
                request.reviewDate(),
                LocalDate.now()
        );
    }

    public NoteResponse update(Long id, CreateNoteRequest request) {
        // TODO: buscar por id no ManualNoteRepository, atualizar campos e salvar
        return new NoteResponse(
                id,
                request.title(),
                request.body(),
                request.files(),
                request.tags(),
                request.author(),
                request.reviewDate(),
                LocalDate.now()
        );
    }
}