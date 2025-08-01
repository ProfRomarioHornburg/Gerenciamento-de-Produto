package br.senai.sc.product_management.controller;

import br.senai.sc.product_management.dto.ProdutoResponse;
import br.senai.sc.product_management.entity.Produto;
import br.senai.sc.product_management.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
2.	Produto
●	Criar produto vinculado a uma categoria existente
●	Listar todos os produtos
●	Buscar produto por ID
●	Atualizar produto
●	Excluir produto
 */
@AllArgsConstructor
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse criarProduto(@RequestBody @Valid Produto produto) {
        return produtoService.criarProduto(produto)
                .convertToResponse();
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoResponse> listarProdutos() {
        return produtoService.listarProdutos()
                .stream().map(Produto::convertToResponse).toList();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutoResponse buscarProdutoPorId(@PathVariable Long id) {
        return produtoService.buscarProdutoPorId(id)
                .convertToResponse();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutoResponse atualizarProduto(@PathVariable Long id,
                                    @RequestBody @Valid Produto produto) {
        return produtoService.atualizarProduto(id, produto)
                .convertToResponse();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirProduto(@PathVariable Long id) {
        produtoService.excluirProduto(id);
    }

}
