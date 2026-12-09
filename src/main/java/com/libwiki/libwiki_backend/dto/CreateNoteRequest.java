package com.libwiki.libwiki_backend.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;

public record CreateNoteRequest(
        @NotBlank(message = "O título é obrigatório")
        String title,

        @NotBlank(message = "O conteúdo da anotação é obrigatório")
        String body,

        List<String> files,
        List<String> tags,

        @NotBlank(message = "O autor é obrigatório")
        String author,

        LocalDate reviewDate
) {
}