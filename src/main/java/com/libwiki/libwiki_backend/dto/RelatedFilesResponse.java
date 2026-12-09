package com.libwiki.libwiki_backend.dto;

import java.util.List;

public record RelatedFilesResponse(
        String path,
        List<RelatedFileItem> related
) {
}