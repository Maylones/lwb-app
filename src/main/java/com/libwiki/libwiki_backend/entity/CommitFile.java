
package com.libwiki.libwiki_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "commit_files")
public class CommitFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "commit_hash", nullable = false)
    private CommitRecord commit;

    @Column(name = "path", nullable = false, columnDefinition = "TEXT")
    private String path;

    @Column(name = "change_type", length = 30)
    private String changeType;

    @Column(name = "additions", nullable = false)
    private Integer additions = 0;

    @Column(name = "deletions", nullable = false)
    private Integer deletions = 0;

    public CommitFile() {
    }

    public Long getId() {
        return id;
    }

    public CommitRecord getCommit() {
        return commit;
    }

    public void setCommit(CommitRecord commit) {
        this.commit = commit;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public Integer getAdditions() {
        return additions;
    }

    public void setAdditions(Integer additions) {
        this.additions = additions;
    }

    public Integer getDeletions() {
        return deletions;
    }

    public void setDeletions(Integer deletions) {
        this.deletions = deletions;
    }
}
