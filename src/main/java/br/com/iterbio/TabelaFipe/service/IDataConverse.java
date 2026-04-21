package br.com.iterbio.TabelaFipe.service;

import java.util.List;

public interface IDataConverse {

    <T> T getData(String json, Class<T> classe);

    <T> List<T> getDataList(String json, Class<T> classe);
}
