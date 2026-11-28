package br.com.allyson.fipeProj.principal;

import java.util.Scanner;

public class Principal {

    private final String ADRESS;

    Scanner scanner = new Scanner(System.in);

    public Principal(){
        ADRESS = "https://parallelum.com.br/fipe/api/v1/";
    }

    public void showMenu(){
        System.out.println("""
                What are you looking for?
                1 - car
                2 - motorcycle
                3 - truck
                """);

        int userVehicle = scanner.nextInt();
        scanner.nextLine();

        String vehicle = "";
        switch (userVehicle){
            case 1:
                vehicle = "carro";
                break;
            case 2:
                vehicle = "moto";
                break;
            case 3:
                vehicle = "caminhao";
                break;
            default:
                System.out.println("burro");
                break;
        }

        System.out.println(vehicle);
    }
}
