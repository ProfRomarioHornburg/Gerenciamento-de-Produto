package br.senai.sc.product_management.entity;

import br.senai.sc.product_management.dto.CategoriaSemProdutoResponse;
import br.senai.sc.product_management.dto.ProdutoResponse;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotEmpty(message = "O nome não pode estar vazio")
    private String nome;

    @Column(nullable = false)
    @NotEmpty(message = "A descrição não pode estar vazia")
    private String descricao;

    @Column(nullable = false)
    @NotNull(message = "O preço não pode ser nulo")
    private Double preco;

    @Column(nullable = false)
    @NotNull(message = "A data de cadastro não pode ser nula")
    private LocalDate dataCadastro;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    @NotNull
    private Categoria categoria;

    public ProdutoResponse convertToResponse() {
        return new ProdutoResponse(
                this.id,
                this.nome,
                this.descricao,
                this.preco,
                this.categoria != null ? new CategoriaSemProdutoResponse(
                        this.categoria.getId(),
                        this.categoria.getNome()
                ) : null
        );
    }
}
