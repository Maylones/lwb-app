package com.libwiki.libwiki_backend.service;

import com.libwiki.libwiki_backend.dto.SearchResponse;
import com.libwiki.libwiki_backend.dto.SearchResultItem;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SearchService {

    public SearchResponse search(String query) {
        String normalizedQuery = query == null ? "" : query.trim();

        // TODO: substituir pelos resultados reais de commits, arquivos e notas via repositories
        List<SearchResultItem> results = List.of(
                new SearchResultItem(
                        "commit",
                        null,
                        "Corrige cálculo de desconto acumulado",
                        highlight(normalizedQuery, "Corrige cálculo de " + normalizedQuery + " acumulado"),
                        "src/main/java/loja/PedidoService.java",
                        "Maria Souza",
                        LocalDate.of(2026, 2, 2),
                        "https://github.com/org/repo/commit/a1b2c3d"
                ),
                new SearchResultItem(
                        "file",
                        null,
                        "DescontoRegra.java",
                        "src/main/java/loja/<mark>Desconto</mark>Regra.java",
                        "src/main/java/loja/DescontoRegra.java",
                        null,
                        null,
                        null
                ),
                new SearchResultItem(
                        "note",
                        12L,
                        "Regra de desconto para clientes ativos",
                        highlight(normalizedQuery, "Clientes ativos há mais de um ano recebem " + normalizedQuery + " de 10%"),
                        "src/main/java/loja/DescontoRegra.java",
                        "João Lima",
                        LocalDate.of(2026, 2, 10),
                        null
                )
        );

        return new SearchResponse(normalizedQuery, results.size(), results);
    }

    private String highlight(String term, String text) {
        if (term.isBlank()) {
            return text;
        }
        return text.replaceAll("(?i)(" + java.util.regex.Pattern.quote(term) + ")", "<mark>$1</mark>");
    }
}