package br.senai.sc.product_management.controller;

import br.senai.sc.product_management.dto.CategoriaResponse;
import br.senai.sc.product_management.entity.Categoria;
import br.senai.sc.product_management.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
1.	Categoria
●	Criar categoria
●	Listar todas as categorias
●	Buscar categoria por ID
●	Atualizar categoria
●	Excluir categoria
 */

@RestController
@RequestMapping("/categorias")
@AllArgsConstructor
public class CategoriaController {
    
    private final CategoriaService categoriaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse criarCategoria(@RequestBody @Valid Categoria categoria) {
        return categoriaService.criarCategoria(categoria)
                .convertToResponse();
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CategoriaResponse> listarCategorias() {
        return categoriaService.listarCategorias()
                .stream().map(Categoria::convertToResponse).toList();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CategoriaResponse buscarCategoriaPorId(@PathVariable Long id) {
        return categoriaService.buscarCategoriaPorId(id)
                .convertToResponse();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CategoriaResponse atualizarCategoria(@PathVariable Long id,
                                    @RequestBody @Valid Categoria categoria) {
        return categoriaService.atualizarCategoria(id, categoria)
                .convertToResponse();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirCategoria(@PathVariable Long id) {
        categoriaService.excluirCategoria(id);
    }
    
}
