package br.com.allyson.fipeProj.model;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record DataModel(
        @JsonAlias("modelos") List<Models> models
) {
    public record Models(
            @JsonAlias("codigo") String code,
            @JsonAlias("nome") String nome
    ){}
}
