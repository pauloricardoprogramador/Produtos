package com.example.store.service;
import com.example.store.models.Produtos;
import com.example.store.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Produtos> listarTodosOsProdutos(){
        return produtoRepository.findAll();
    }

    public Produtos cadastrarProduto(Produtos produto){
        return  produtoRepository.save(produto);
    }

    public Produtos buscarProduto(Long id){
        return  produtoRepository.findById(id).orElse(null);
    }

    public  Produtos atualizarProduto (Long id, Produtos produto){
      if(produtoRepository.existsById(id)){
          produto.setId(id);
          return produtoRepository.save(produto);
      }
      return  null;
    }

    public void deletarProduto(Long id){
          produtoRepository.deleteById(id);
    }

}
