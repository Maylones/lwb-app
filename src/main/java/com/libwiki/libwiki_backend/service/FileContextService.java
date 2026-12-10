package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.*;
import com.libwiki.libwiki_backend.entity.CommitFile;
import com.libwiki.libwiki_backend.entity.CommitRecord;
import com.libwiki.libwiki_backend.entity.ManualNote;
import com.libwiki.libwiki_backend.repository.CommitFileRepository;
import com.libwiki.libwiki_backend.repository.ManualNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FileContextService {

    private final CommitFileRepository commitFileRepository;
    private final ManualNoteRepository manualNoteRepository;

    public FileContextService(
            CommitFileRepository commitFileRepository,
            ManualNoteRepository manualNoteRepository
    ) {
        this.commitFileRepository = commitFileRepository;
        this.manualNoteRepository = manualNoteRepository;
    }

    @Transactional(readOnly = true)
    public FileHistoryResponse getHistory(String path) {
        List<CommitFile> commitFiles = commitFileRepository.findByPath(path);
        List<ManualNote> notes = manualNoteRepository.findByFilePath(path);

        List<HistoryEntry> history = new ArrayList<>();
        Map<String, Long> commitCountByAuthor = new HashMap<>();

        for (CommitFile cf : commitFiles) {
            CommitRecord commit = cf.getCommit();
            LocalDate commitDate = commit.getDate() != null ? commit.getDate().toLocalDate() : null;

            history.add(new HistoryEntry(
                    "commit",
                    commit.getHash(),
                    null,
                    commit.getAuthor(),
                    commitDate,
                    commit.getMessage(),
                    commit.getTicket(),
                    null
            ));

            commitCountByAuthor.merge(commit.getAuthor(), 1L, Long::sum);
        }

        for (ManualNote note : notes) {
            LocalDate noteDate = note.getCreatedAt() != null ? note.getCreatedAt().toLocalDate() : null;

            history.add(new HistoryEntry(
                    "note",
                    null,
                    note.getId(),
                    note.getAuthor(),
                    noteDate,
                    null,
                    null,
                    note.getTitle()
            ));
        }

        // Ordena do mais recente para o mais antigo
        history.sort(Comparator.comparing(
                HistoryEntry::date,
                Comparator.nullsLast(Comparator.reverseOrder())
        ));

        List<AuthorExpert> experts = commitCountByAuthor.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(entry -> new AuthorExpert(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());

        return new FileHistoryResponse(path, history, experts);
    }

    @Transactional(readOnly = true)
    public RelatedFilesResponse getRelated(String path) {
        List<Object[]> rows = commitFileRepository.findRelatedFiles(path);

        List<RelatedFileItem> related = rows.stream()
                .map(row -> new RelatedFileItem(
                        (String) row[0],
                        ((Number) row[1]).intValue()
                ))
                .toList();

        return new RelatedFilesResponse(path, related);
    }
}