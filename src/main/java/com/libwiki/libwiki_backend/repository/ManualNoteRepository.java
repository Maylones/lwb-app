package com.libwiki.libwiki_backend.repository;

import com.libwiki.libwiki_backend.entity.ManualNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ManualNoteRepository extends JpaRepository<ManualNote, Long> {

    List<ManualNote> findByAuthorIgnoreCase(String author);

    List<ManualNote> findByTitleContainingIgnoreCase(String title);

}