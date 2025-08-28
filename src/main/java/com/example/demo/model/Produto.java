// Arquivo: Produto.java
package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // Diz ao JPA que esta classe é uma tabela no banco de dados
@Getter // Cria automaticamente os métodos "get" para todos os campos
@Setter // Cria automaticamente os métodos "set" para todos os campos
@NoArgsConstructor // Cria um construtor vazio, necessário para o JPA
public class Produto {

    @Id // Marca este campo como a chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Diz ao banco para gerar o valor do ID automaticamente
    private Long id;
    private String nome;
    private double precoCusto;
    private double precoVenda;
    private int quantidadeEstoque;

    // Você pode ter um construtor com todos os campos, mas com o @NoArgsConstructor
    // o Spring consegue criar o objeto mesmo sem um construtor explícito.
}