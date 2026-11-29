package br.com.allyson.fipeProj.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataVehicle(@JsonAlias("codigo") String code,
                          @JsonAlias("nome") String name) {
}
