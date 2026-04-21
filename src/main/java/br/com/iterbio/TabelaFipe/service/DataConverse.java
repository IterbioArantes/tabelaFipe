package br.com.iterbio.TabelaFipe.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class DataConverse implements IDataConverse {

    ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> classe) {

        try {
            return mapper.readValue(json,classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> List<T> getDataList(String json, Class<T> classe) {

        JavaType list = mapper.getTypeFactory().constructCollectionType(List.class,classe);

        try{
            return mapper.readValue(json,list);

        }catch (JsonProcessingException e){
            throw new RuntimeException(e);
        }

    }

}
