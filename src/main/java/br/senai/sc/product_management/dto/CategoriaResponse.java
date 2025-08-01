package br.senai.sc.product_management.dto;

import java.util.List;

public record CategoriaResponse (
        Long id,
        String nome,
        List<ProdutoSemCategoriaResponse> produtos
) {
}
