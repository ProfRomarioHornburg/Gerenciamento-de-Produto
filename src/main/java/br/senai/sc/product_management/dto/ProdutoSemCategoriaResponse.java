package br.senai.sc.product_management.dto;

public record ProdutoSemCategoriaResponse(
        Long id,
        String nome,
        String descricao,
        Double preco) {
}
