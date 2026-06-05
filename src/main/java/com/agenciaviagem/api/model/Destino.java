package com.agenciaviagem.api.model;

import java.math.BigDecimal;

public class Destino {

    private Long id;
    private String nome;
    private String localizacao;
    private String descricao;
    private BigDecimal precoPacote;
    private Integer diasPacote;
    private Integer vagasDisponiveis;
    private Double mediaAvaliacao;
    private Integer quantidadeAvaliacoes;

    public Destino() {
    }

    public Destino(
            Long id,
            String nome,
            String localizacao,
            String descricao,
            BigDecimal precoPacote,
            Integer diasPacote,
            Integer vagasDisponiveis,
            Double mediaAvaliacao,
            Integer quantidadeAvaliacoes
    ) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.descricao = descricao;
        this.precoPacote = precoPacote;
        this.diasPacote = diasPacote;
        this.vagasDisponiveis = vagasDisponiveis;
        this.mediaAvaliacao = mediaAvaliacao;
        this.quantidadeAvaliacoes = quantidadeAvaliacoes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPrecoPacote() {
        return precoPacote;
    }

    public void setPrecoPacote(BigDecimal precoPacote) {
        this.precoPacote = precoPacote;
    }

    public Integer getDiasPacote() {
        return diasPacote;
    }

    public void setDiasPacote(Integer diasPacote) {
        this.diasPacote = diasPacote;
    }

    public Integer getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public void setVagasDisponiveis(Integer vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
    }

    public Double getMediaAvaliacao() {
        return mediaAvaliacao;
    }

    public void setMediaAvaliacao(Double mediaAvaliacao) {
        this.mediaAvaliacao = mediaAvaliacao;
    }

    public Integer getQuantidadeAvaliacoes() {
        return quantidadeAvaliacoes;
    }

    public void setQuantidadeAvaliacoes(Integer quantidadeAvaliacoes) {
        this.quantidadeAvaliacoes = quantidadeAvaliacoes;
    }
}
