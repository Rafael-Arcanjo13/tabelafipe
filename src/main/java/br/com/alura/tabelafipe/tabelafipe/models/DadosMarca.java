package br.com.alura.tabelafipe.tabelafipe.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosMarca(String codigo, String nome) {
}
