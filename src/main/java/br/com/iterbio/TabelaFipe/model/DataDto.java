package br.com.iterbio.TabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DataDto(@JsonAlias("codigo") String code, @JsonAlias("nome") String name) {


}
