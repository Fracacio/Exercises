package br.com.allyson.fipeProj.principal;

import br.com.allyson.fipeProj.model.DataModel;
import br.com.allyson.fipeProj.model.DataVehicle;
import br.com.allyson.fipeProj.model.DataYear;
import br.com.allyson.fipeProj.model.Vehicle;
import br.com.allyson.fipeProj.service.ApiUsage;
import br.com.allyson.fipeProj.service.ConvertData;
import tools.jackson.core.type.TypeReference;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private ApiUsage apiUsage = new ApiUsage();
    private ConvertData convertData = new ConvertData();

    private final String ADRESS;

    Scanner scanner = new Scanner(System.in);

    public Principal(){
        ADRESS = "https://parallelum.com.br/fipe/api/v1/";
    }

    public void showMenu() {
        System.out.println("""
                What are you looking for?
                1 - car
                2 - motorcycle
                3 - truck
                """);

        int userVehicle = scanner.nextInt();
        scanner.nextLine();

        String vehicle = "";
        switch (userVehicle) {
            case 1:
                vehicle = "carros";
                break;
            case 2:
                vehicle = "motos";
                break;
            case 3:
                vehicle = "caminhoes";
                break;
            default:
                System.out.println("burro");
                break;
        }

        TypeReference<List<DataVehicle>> vehicleList = new TypeReference<List<DataVehicle>>() {};

        var json = apiUsage.getData(ADRESS + vehicle + "/marcas");
        List<DataVehicle> vehicles = convertData.getData(json, vehicleList);

        vehicles.forEach(System.out::println);


        System.out.println("Write down the vehicle`s brand code you want to know about");
        String bChoose = scanner.nextLine();

        json = apiUsage.getData(ADRESS + vehicle + "/marcas/" + bChoose + "/modelos");
        DataModel models = convertData.getData(json, DataModel.class);

        models.models()
                .forEach(m ->{
                    System.out.println("Code: " + m.code() + " Name: " + m.nome());
                });

        System.out.println("Type an excerpt from the vehicle`s name");
        String vNameExcerpt = scanner.nextLine();

        models.models().stream()
                .filter(m -> m.nome().toLowerCase().contains(vNameExcerpt.toLowerCase()))
                .forEach(m ->{
                    System.out.println("Code: " + m.code() + " Name: " + m.nome());
                });

        System.out.println("Type the chosen vehicle`s code");
        int vFinal = scanner.nextInt();
        scanner.nextLine();

        TypeReference<List<DataYear>> vYearList = new TypeReference<List<DataYear>>() {};

        json = apiUsage.getData(ADRESS + vehicle + "/marcas/" + bChoose + "/modelos/" + vFinal + "/anos/");
        List<DataYear> vYears = convertData.getData(json, vYearList); // storaging all years

        int numOfYears = vYears.toArray().length;

        List<DataYear> finalYear = vYears.stream()
                .collect(Collectors.toList());

        for(int i = 0; i<numOfYears; i++){
            json = apiUsage.getData(ADRESS + vehicle + "/marcas/" + bChoose + "/modelos/" + vFinal + "/anos/" + finalYear.get(i).getDate());
            Vehicle vehiclesFinal = convertData.getData(json, Vehicle.class);

            System.out.println(vehiclesFinal.getValue() + "|" + vehiclesFinal.getBrand() + "|" + vehiclesFinal.getModel());
        }

    }
}
