package com.example.store.controller;

import com.example.store.models.Produtos;
import com.example.store.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @GetMapping
    public List<Produtos> buscarTodosOsProdutos(){
        return  service.listarTodosOsProdutos();
    }

    @PostMapping
    public Produtos cadastrarProduto(@RequestBody Produtos produto){
        return  service.cadastrarProduto(produto);
    }

    @GetMapping("/{id}")
    public Produtos buscarUnicoProduto(@PathVariable Long id){
        return  service.buscarProduto(id);
    }

    @PutMapping("/{id}")
    public Produtos atualizarDadosDoProduto(@PathVariable Long id, @RequestBody Produtos produto){
        return  service.atualizarProduto(id, produto);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable Long id){
        service.deletarProduto(id);
    }
}
