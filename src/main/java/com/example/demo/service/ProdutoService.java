package com.example.demo.service;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Indica que esta classe é um componente de serviço
public class ProdutoService {

    @Autowired // Injete a dependência do ProdutoRepository
    private ProdutoRepository produtoRepository;

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    // Agora, a lógica que você tinha antes!
    public Produto adicionarEstoque(Long id, int quantidade) {
        Optional<Produto> produtoOptional = produtoRepository.findById(id);
        if (produtoOptional.isPresent()) {
            Produto produto = produtoOptional.get();
            if (quantidade > 0) {
                produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);
                return produtoRepository.save(produto);
            }
        }
        return null; // ou lançar uma exceção
    }

    public Produto removerEstoque(Long id, int quantidade) {
        Optional<Produto> produtoOptional = produtoRepository.findById(id);
        if (produtoOptional.isPresent()) {
            Produto produto = produtoOptional.get();
            if (quantidade > 0 && produto.getQuantidadeEstoque() >= quantidade) {
                produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
                return produtoRepository.save(produto);
            }
        }
        return null; // ou lançar uma exceção
    }

    // Método para deletar um produto
    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }
}