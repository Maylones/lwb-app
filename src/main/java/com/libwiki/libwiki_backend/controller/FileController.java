package com.libwiki.libwiki_backend.controller;

import com.libwiki.libwiki_backend.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
public class FileController {

    @GetMapping("/history")
    public ResponseEntity<FileHistoryResponse> getHistory(@RequestParam("path") String path) {
        List<HistoryEntry> history = List.of(
                new HistoryEntry(
                        "commit",
                        "a1b2c3d",
                        null,
                        "Maria Souza",
                        LocalDate.of(2026, 2, 2),
                        "Corrige cálculo de desconto acumulado",
                        "#128",
                        null
                ),
                new HistoryEntry(
                        "note",
                        null,
                        12L,
                        "João Lima",
                        LocalDate.of(2026, 2, 10),
                        null,
                        null,
                        "Regra de desconto para clientes ativos"
                )
        );

        List<AuthorExpert> experts = List.of(
                new AuthorExpert("Maria Souza", 14),
                new AuthorExpert("João Lima", 6)
        );

        return ResponseEntity.ok(new FileHistoryResponse(path, history, experts));
    }

    @GetMapping("/related")
    public ResponseEntity<RelatedFilesResponse> getRelated(@RequestParam("path") String path) {
        List<RelatedFileItem> related = List.of(
                new RelatedFileItem("src/main/java/loja/DescontoRegra.java", 9),
                new RelatedFileItem("src/main/java/loja/PedidoController.java", 6)
        );

        return ResponseEntity.ok(new RelatedFilesResponse(path, related));
    }
}