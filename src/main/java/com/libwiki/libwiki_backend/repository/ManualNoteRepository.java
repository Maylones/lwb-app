package com.libwiki.libwiki_backend.repository;

import com.libwiki.libwiki_backend.entity.ManualNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ManualNoteRepository extends JpaRepository<ManualNote, Long> {

    List<ManualNote> findByAuthorIgnoreCase(String author);

    List<ManualNote> findByTitleContainingIgnoreCase(String title);

    List<ManualNote> findByTitleContainingIgnoreCaseOrBodyContainingIgnoreCase(String title, String body);

    @Query("SELECT DISTINCT n FROM ManualNote n JOIN n.files f WHERE f = :path")
    List<ManualNote> findByFilePath(@Param("path") String path);
}