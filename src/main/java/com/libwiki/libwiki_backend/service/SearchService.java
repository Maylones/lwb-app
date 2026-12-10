package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.SearchResponse;
import com.libwiki.libwiki_backend.dto.SearchResultItem;
import com.libwiki.libwiki_backend.entity.CommitFile;
import com.libwiki.libwiki_backend.entity.CommitRecord;
import com.libwiki.libwiki_backend.entity.ManualNote;
import com.libwiki.libwiki_backend.repository.CommitFileRepository;
import com.libwiki.libwiki_backend.repository.CommitRepository;
import com.libwiki.libwiki_backend.repository.ManualNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@Service
public class SearchService {

    private final CommitRepository commitRepository;
    private final CommitFileRepository commitFileRepository;
    private final ManualNoteRepository manualNoteRepository;

    public SearchService(
            CommitRepository commitRepository,
            CommitFileRepository commitFileRepository,
            ManualNoteRepository manualNoteRepository
    ) {
        this.commitRepository = commitRepository;
        this.commitFileRepository = commitFileRepository;
        this.manualNoteRepository = manualNoteRepository;
    }

    @Transactional(readOnly = true)
    public SearchResponse search(String query) {
        String term = query == null ? "" : query.trim();
        if (term.isBlank()) {
            return new SearchResponse("", 0, List.of());
        }

        List<SearchResultItem> results = new ArrayList<>();

        // 1. Commits que batem na mensagem ou no ticket
        List<CommitRecord> commits = commitRepository
                .findByMessageContainingIgnoreCaseOrTicketContainingIgnoreCase(term, term);

        for (CommitRecord commit : commits) {
            List<CommitFile> files = commitFileRepository.findByCommit_Hash(commit.getHash());
            String primaryPath = files.isEmpty() ? null : files.getFirst().getPath();
            String url = buildCommitUrl(commit.getRepository(), commit.getHash());

            results.add(new SearchResultItem(
                    "commit",
                    null,
                    commit.getMessage(),
                    highlight(term, commit.getMessage()),
                    primaryPath,
                    commit.getAuthor(),
                    commit.getDate() != null ? commit.getDate().toLocalDate() : null,
                    url
            ));
        }

        // 2. Arquivos únicos que batem no path
        List<CommitFile> matchingFiles = commitFileRepository.findByPathContainingIgnoreCase(term);
        Set<String> uniquePaths = new LinkedHashSet<>();
        for (CommitFile cf : matchingFiles) {
            uniquePaths.add(cf.getPath());
        }

        for (String path : uniquePaths) {
            String fileName = path.contains("/") ? path.substring(path.lastIndexOf('/') + 1) : path;
            results.add(new SearchResultItem(
                    "file",
                    null,
                    fileName,
                    highlight(term, path),
                    path,
                    null,
                    null,
                    null
            ));
        }

        // 3. Notas manuais que batem no título ou no corpo
        List<ManualNote> notes = manualNoteRepository
                .findByTitleContainingIgnoreCaseOrBodyContainingIgnoreCase(term, term);

        for (ManualNote note : notes) {
            String primaryPath = note.getFiles().stream().findFirst().orElse(null);
            results.add(new SearchResultItem(
                    "note",
                    note.getId(),
                    note.getTitle(),
                    highlight(term, note.getBody()),
                    primaryPath,
                    note.getAuthor(),
                    note.getCreatedAt() != null ? note.getCreatedAt().toLocalDate() : null,
                    null
            ));
        }

        return new SearchResponse(term, results.size(), results);
    }

    private String buildCommitUrl(String repository, String hash) {
        if (repository == null || repository.isBlank() || hash == null) {
            return null;
        }
        if (repository.startsWith("http://") || repository.startsWith("https://")) {
            String cleanRepo = repository.endsWith("/") ? repository.substring(0, repository.length() - 1) : repository;
            return cleanRepo + "/commit/" + hash;
        }
        return "https://github.com/" + repository + "/commit/" + hash;
    }

    private String highlight(String term, String text) {
        if (text == null || term.isBlank()) {
            return text;
        }
        return text.replaceAll("(?i)(" + Pattern.quote(term) + ")", "<mark>$1</mark>");
    }
}