package com.libwiki.libwiki_backend.dto;

public record RelatedFileItem(
        String path,
        int timesChangedTogether
) {
}