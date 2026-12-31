package br.com.artistflow.cliente.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Cliente  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column( nullable = false, unique = true)
    private String telefone;
    private LocalDateTime dataCriacao;
    private boolean ativo = true;

    @PrePersist
    private void definirDataCriacao(){
        dataCriacao = LocalDateTime.now();
    }

    public Long getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getTelefone(){
        return telefone;
    }

    public LocalDateTime getDataCriacao(){
        return dataCriacao;
    }

    public boolean isAtivo(){
        return ativo;
    }

    public boolean reativar() {
        if (ativo) {
            return false;
        } else {
            ativo = true;
            return true;
        }
    }

    public boolean desativar(){
        if (!ativo){
            return false;
        }else {
            ativo = false;
            return true;
        }
    }

}
