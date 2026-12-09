package com.libwiki.libwiki_backend.dto;

import java.util.List;

public record SearchResponse(
        String query,
        int total,
        List<SearchResultItem> results
) {
}