package com.libwiki.libwiki_backend.dto;

import java.time.LocalDate;
import java.util.List;

public record NoteResponse(
        Long id,
        String title,
        String body,
        List<String> files,
        List<String> tags,
        String author,
        LocalDate reviewDate,
        LocalDate createdAt
) {
}