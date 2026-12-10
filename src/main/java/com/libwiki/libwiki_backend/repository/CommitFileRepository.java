package com.libwiki.libwiki_backend.repository;

import com.libwiki.libwiki_backend.entity.CommitFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommitFileRepository extends JpaRepository<CommitFile, Long> {

    List<CommitFile> findByPath(String path);

    List<CommitFile> findByCommit_Hash(String hash);

    List<CommitFile> findByPathContainingIgnoreCase(String pathFragment);

    @Query("""
            SELECT cf2.path, COUNT(cf2)
            FROM CommitFile cf1
            JOIN CommitFile cf2 ON cf1.commit.hash = cf2.commit.hash
            WHERE cf1.path = :path AND cf2.path <> :path
            GROUP BY cf2.path
            ORDER BY COUNT(cf2) DESC
            """)
    List<Object[]> findRelatedFiles(@Param("path") String path);

}