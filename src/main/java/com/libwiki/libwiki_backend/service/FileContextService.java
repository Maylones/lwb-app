package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FileContextService {

    public FileHistoryResponse getHistory(String path) {
        // TODO: buscar commits e notas do arquivo + ranking de autores nos repositories do Bruno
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

        return new FileHistoryResponse(path, history, experts);
    }

    public RelatedFilesResponse getRelated(String path) {
        // TODO: buscar co-alterações de arquivos no CommitFileRepository
        List<RelatedFileItem> related = List.of(
                new RelatedFileItem("src/main/java/loja/DescontoRegra.java", 9),
                new RelatedFileItem("src/main/java/loja/PedidoController.java", 6)
        );

        return new RelatedFilesResponse(path, related);
    }
}