package br.com.iterbio.TabelaFipe.main;

import br.com.iterbio.TabelaFipe.model.DataDto;
import br.com.iterbio.TabelaFipe.model.ModelsDto;
import br.com.iterbio.TabelaFipe.model.VehicleDto;
import br.com.iterbio.TabelaFipe.service.ApiRequest;
import br.com.iterbio.TabelaFipe.service.DataConverse;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    private Scanner sc = new Scanner(System.in);
    private final ApiRequest execApi = new ApiRequest();
    private final DataConverse dtCv = new DataConverse();
    private final String URL_BASE = "https://parallelum.com.br/fipe/api/v1/";

    public void menu (String type){

        String url;

        if(type.toLowerCase().contains("car")){
            url = URL_BASE.concat("carros/marcas");
        }else if(type.toLowerCase().contains("mot")){
            url = URL_BASE.concat("motos/marcas");
        }else{
            url = URL_BASE.concat("caminhoes/marcas");
        }

        var json = execApi.getData(url);
        System.out.println("URL: " + url);
        System.out.println("Makes: " + json);

        List<DataDto> makesList = dtCv.getDataList(json, DataDto.class);

        makesList.stream().sorted(Comparator.comparingInt(x-> Integer.parseInt(x.code()))).forEach(System.out::println);

        System.out.println("-----------------------------");
        System.out.println("Make Code: ");

        String code = sc.nextLine();

        url += "/" + code + "/modelos";

        System.out.println(url);

        json = execApi.getData(url);

        ModelsDto modelsDto = dtCv.getData(json, ModelsDto.class);

        modelsDto.models().stream().sorted(Comparator.comparingInt(x-> Integer.parseInt(x.code()))).forEach(System.out::println);

        System.out.println("-----------------------------");
        System.out.println("Model Code or Name: ");

        code = sc.nextLine();

        try{
            url += "/" + Integer.parseInt(code) + "/anos";
        }catch (NumberFormatException e){

            List<DataDto> listModels = new ArrayList<>();

            while(true){
                String name = code.toLowerCase();

                listModels = modelsDto.models().stream().filter(x->x.name().toLowerCase().matches(".*\\b" + name + "\\b.*"))
                        .toList();

                if(!listModels.isEmpty()){
                    break;
                }
                System.out.println("Model not found. Please type another model: ");
                code = sc.nextLine();
            }

            listModels.stream().sorted(Comparator.comparing(x-> Integer.parseInt(x.code()))).forEach(System.out::println);

            System.out.println("Model Code: ");
            code = sc.nextLine();

            url += "/" + code + "/anos";

        }

        json = execApi.getData(url);
        System.out.println(url);

        List<DataDto> listYears = dtCv.getDataList(json, DataDto.class);

        System.out.println("-----------------------------");
        System.out.println("Option 1 or 2: ");
        String option = sc.nextLine();

        if(option.equals("1")){

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-M");

            listYears.stream().sorted(Comparator.comparing(x-> {

                try{
                    return YearMonth.parse(x.code(),formatter).atDay(1);
                }catch (DateTimeParseException e){
                    return LocalDate.MIN;
                }

            })).forEach(System.out::println);

            System.out.println("-----------------------------");
            System.out.println("Year Code: ");

            code = sc.nextLine();

            url += "/" + code;

            json = execApi.getData(url);
            System.out.println(url);

            VehicleDto vehicleDto = dtCv.getData(json,VehicleDto.class);

            System.out.println(vehicleDto);
        }else{

            for(int i = 0; i< listYears.size(); i++){
                json = execApi.getData(url + "/" + listYears.get(i).code());

                System.out.println(dtCv.getData(json,VehicleDto.class));
            }
        }
    }
}
