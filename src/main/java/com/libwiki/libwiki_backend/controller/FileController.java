package com.libwiki.libwiki_backend.controller;

import com.libwiki.libwiki_backend.dto.FileHistoryResponse;
import com.libwiki.libwiki_backend.dto.RelatedFilesResponse;
import com.libwiki.libwiki_backend.service.FileContextService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FileController {

    private final FileContextService fileContextService;

    public FileController(FileContextService fileContextService) {
        this.fileContextService = fileContextService;
    }

    @GetMapping("/history")
    public ResponseEntity<FileHistoryResponse> getHistory(@RequestParam("path") String path) {
        return ResponseEntity.ok(fileContextService.getHistory(path));
    }

    @GetMapping("/related")
    public ResponseEntity<RelatedFilesResponse> getRelated(@RequestParam("path") String path) {
        return ResponseEntity.ok(fileContextService.getRelated(path));
    }
}