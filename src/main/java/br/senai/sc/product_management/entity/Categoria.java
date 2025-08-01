package br.senai.sc.product_management.entity;

import br.senai.sc.product_management.dto.CategoriaResponse;
import br.senai.sc.product_management.dto.CategoriaSemProdutoResponse;
import br.senai.sc.product_management.dto.ProdutoSemCategoriaResponse;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Categoria {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column
        private String nome;

        @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
        private List<Produto> produtos;

        public CategoriaResponse convertToResponse() {
            List<Produto> produtosList = this.produtos != null ? this.produtos : List.of();
            return new CategoriaResponse(
                    this.id,
                    this.nome,
                    produtosList.stream()
                            .map(produto -> new ProdutoSemCategoriaResponse(
                                    produto.getId(),
                                    produto.getNome(),
                                    produto.getDescricao(),
                                    produto.getPreco()
                            ))
                            .toList()
            );
        }

        public CategoriaSemProdutoResponse convertToResponseSemProduto() {
            return new CategoriaSemProdutoResponse(
                    this.id,
                    this.nome
            );
        }
}
