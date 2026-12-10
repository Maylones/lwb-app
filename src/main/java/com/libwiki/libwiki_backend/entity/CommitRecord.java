
package com.libwiki.libwiki_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;

@Entity
@Table(name = "commits")
public class CommitRecord {

    @Id
    @Column(name = "hash", length = 64, nullable = false)
    private String hash;

    @Column(name = "repository", nullable = false, length = 255)
    private String repository;

    @Column(name = "author", nullable = false, length = 255)
    private String author;

    @Column(name = "date", nullable = false)
    private OffsetDateTime date;

    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "ticket", length = 255)
    private String ticket;

    // Construtor exigido pelo JPA
    public CommitRecord() {
    }

    public CommitRecord(String hash, String repository, String author,
                        OffsetDateTime date, String message, String ticket) {
        this.hash = hash;
        this.repository = repository;
        this.author = author;
        this.date = date;
        this.message = message;
        this.ticket = ticket;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getRepository() {
        return repository;
    }

    public void setRepository(String repository) {
        this.repository = repository;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public OffsetDateTime getDate() {
        return date;
    }

    public void setDate(OffsetDateTime date) {
        this.date = date;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }
}
