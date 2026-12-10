package com.libwiki.libwiki_backend.repository;

import com.libwiki.libwiki_backend.entity.CommitRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommitRepository extends JpaRepository<CommitRecord, String> {

    List<CommitRecord> findByAuthorIgnoreCase(String author);

    List<CommitRecord> findByMessageContainingIgnoreCaseOrTicketContainingIgnoreCase(String message, String ticket);

}