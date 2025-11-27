package br.com.alura.tabelafipe.tabelafipe.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosModelo(List<DadosMarca> modelos) {
}
