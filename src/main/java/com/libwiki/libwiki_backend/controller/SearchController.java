package com.libwiki.libwiki_backend.controller;

import com.libwiki.libwiki_backend.dto.SearchResponse;
import com.libwiki.libwiki_backend.dto.SearchResultItem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping
    public ResponseEntity<SearchResponse> search(@RequestParam("q") String query) {
        List<SearchResultItem> mockResults = List.of(
                new SearchResultItem(
                        "commit",
                        null,
                        "Corrige cálculo de desconto acumulado",
                        "Corrige cálculo de <mark>" + query + "</mark> acumulado",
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
                        "Clientes ativos há mais de um ano recebem <mark>" + query + "</mark> de 10%",
                        "src/main/java/loja/DescontoRegra.java",
                        "João Lima",
                        LocalDate.of(2026, 2, 10),
                        null
                )
        );

        return ResponseEntity.ok(new SearchResponse(query, mockResults.size(), mockResults));
    }
}
