package com.example.demo.controller;

import com.example.demo.model.Produto;
import com.example.demo.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Indica que esta classe é um controlador REST
@RequestMapping("/api/produtos") // Define o caminho base para todos os endpoints
@CrossOrigin(origins = "http://localhost:4200")
public class ProdutoController {

    @Autowired // Injete o ProdutoService
    private ProdutoService produtoService;

    // Endpoint para listar todos os produtos
    // GET http://localhost:8080/api/produtos
    @GetMapping
    public List<Produto> listarProdutos() {
        return produtoService.listarProdutos();
    }

    // Endpoint para buscar um produto por ID
    // GET http://localhost:8080/api/produtos/1
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Optional<Produto> produtoOptional = produtoService.buscarPorId(id);
        if (produtoOptional.isPresent()) {
            return new ResponseEntity<>(produtoOptional.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint para criar um novo produto
    // POST http://localhost:8080/api/produtos
    // Recebe um JSON no corpo da requisição
    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto) {
        Produto novoProduto = produtoService.salvarProduto(produto);
        return new ResponseEntity<>(novoProduto, HttpStatus.CREATED);
    }

    // Endpoint para atualizar um produto existente (e o estoque)
    // PUT http://localhost:8080/api/produtos/1/adicionar-estoque?quantidade=10
    @PutMapping("/{id}/adicionar-estoque")
    public ResponseEntity<Produto> adicionarEstoque(@PathVariable Long id, @RequestParam int quantidade) {
        Produto produtoAtualizado = produtoService.adicionarEstoque(id, quantidade);
        if (produtoAtualizado != null) {
            return new ResponseEntity<>(produtoAtualizado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint para registrar uma venda (remover estoque)
    // PUT http://localhost:8080/api/produtos/1/remover-estoque?quantidade=2
    @PutMapping("/{id}/remover-estoque")
    public ResponseEntity<Produto> removerEstoque(@PathVariable Long id, @RequestParam int quantidade) {
        Produto produtoAtualizado = produtoService.removerEstoque(id, quantidade);
        if (produtoAtualizado != null) {
            return new ResponseEntity<>(produtoAtualizado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // Retorna 400 se o estoque for insuficiente
        }
    }

    // Endpoint para deletar um produto
    // DELETE http://localhost:8080/api/produtos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtoService.deletarProduto(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}