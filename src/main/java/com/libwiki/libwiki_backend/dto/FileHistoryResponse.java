package com.libwiki.libwiki_backend.dto;

import java.util.List;

public record FileHistoryResponse(
        String path,
        List<HistoryEntry> history,
        List<AuthorExpert> experts
) {
}