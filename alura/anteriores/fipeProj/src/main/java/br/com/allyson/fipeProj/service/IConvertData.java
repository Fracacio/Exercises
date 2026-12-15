package br.com.allyson.fipeProj.service;

import tools.jackson.core.type.TypeReference;

public interface IConvertData {
    <T> T getData(String json, Class<T> classe);
    <T> T getData(String json, TypeReference<T> classe);
}
