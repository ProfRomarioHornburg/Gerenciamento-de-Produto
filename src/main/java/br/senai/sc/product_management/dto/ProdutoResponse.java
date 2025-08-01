package br.senai.sc.product_management.dto;

public record ProdutoResponse(
        Long id,
        String nome,
        String descricao,
        Double preco,
        CategoriaSemProdutoResponse categoria
) {
}
