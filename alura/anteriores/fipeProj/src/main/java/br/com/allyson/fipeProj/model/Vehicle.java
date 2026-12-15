package br.com.allyson.fipeProj.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public class Vehicle {
    @JsonAlias("Valor")
    private String value;
    @JsonAlias("Marca")
    private String brand;
    @JsonAlias("Modelo")
    private String model;

    public Vehicle(String value, String brand, String model) {
        this.value = value;
        this.brand = brand;
        this.model = model;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
