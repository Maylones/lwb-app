package com.libwiki.libwiki_backend.dto;

import java.time.LocalDate;

public record SearchResultItem(
        String type,
        Long id,
        String title,
        String snippet,
        String path,
        String author,
        LocalDate date,
        String url
) {
}