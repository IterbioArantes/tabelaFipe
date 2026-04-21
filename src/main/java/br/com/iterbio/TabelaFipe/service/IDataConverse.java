package br.com.iterbio.TabelaFipe.service;

public interface IDataConverse {

    <T> T obterDados(String json, Class<T> classe);
}
