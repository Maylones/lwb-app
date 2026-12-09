package com.libwiki.libwiki_backend.dto;

import java.time.LocalDate;

public record HistoryEntry(
        String type,
        String hash,
        Long id,
        String author,
        LocalDate date,
        String message,
        String ticket,
        String title
) {
}