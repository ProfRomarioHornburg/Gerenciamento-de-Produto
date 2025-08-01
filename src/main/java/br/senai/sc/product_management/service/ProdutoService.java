package br.senai.sc.product_management.service;

import br.senai.sc.product_management.entity.Produto;
import br.senai.sc.product_management.repository.ProdutoRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public Produto criarProduto(@Valid Produto produto) {
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarProdutoPorId(Long id) {
        existeProdutoPorId(id);
        return produtoRepository.findById(id).get();
    }

    private void existeProdutoPorId(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado com ID: " + id);
        }
    }

    public Produto atualizarProduto(Long id, @Valid Produto produto) {
        existeProdutoPorId(id);
        produto.setId(id);
        return produtoRepository.save(produto);
    }

    public void excluirProduto(Long id) {
        existeProdutoPorId(id);
        produtoRepository.deleteById(id);
    }
}
