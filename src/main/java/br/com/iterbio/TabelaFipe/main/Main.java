package br.com.iterbio.TabelaFipe.main;

import br.com.iterbio.TabelaFipe.service.ApiRequest;

public class Main {

    private String type;
    private ApiRequest execApi = new ApiRequest();
    private final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";

    public void menu (String type){
        this.type = type;

        String url;

        if(type.toLowerCase().contains("carr")){
            url = URL_BASE.concat("carros/marcas");
        }else if(type.toLowerCase().contains("mot")){
            url = URL_BASE.concat("motos/marcas");
        }else{
            url = URL_BASE.concat("caminhoes/marcas");
        }


        var json = execApi.getData(url);
        System.out.println(url);
        System.out.println(json);
    }


}
