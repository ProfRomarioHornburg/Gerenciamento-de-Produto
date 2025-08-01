package br.senai.sc.product_management.service;

import br.senai.sc.product_management.entity.Categoria;
import br.senai.sc.product_management.repository.CategoriaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public Categoria criarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarCategoriaPorId(Long id) {
        existeCategoriaPorId(id);
        return categoriaRepository.findById(id).get();
    }

    private void existeCategoriaPorId(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoria não encontrada com ID: " + id);
        }
    }

    public Categoria atualizarCategoria(Long id, Categoria categoria) {
        existeCategoriaPorId(id);
        categoria.setId(id);
        return categoriaRepository.save(categoria);
    }

    public void excluirCategoria(Long id) {
        existeCategoriaPorId(id);
        categoriaRepository.deleteById(id);
    }
    
}
