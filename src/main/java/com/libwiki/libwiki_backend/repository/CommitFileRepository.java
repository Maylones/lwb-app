package com.libwiki.libwiki_backend.repository;

import com.libwiki.libwiki_backend.entity.CommitFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommitFileRepository extends JpaRepository<CommitFile, Long> {

    List<CommitFile> findByPath(String path);

    List<CommitFile> findByCommit_Hash(String hash);

}