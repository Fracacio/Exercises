package br.com.allyson.fipeProj.service;

public interface IConvertData {
    <T> T getData(String json, Class<T> classe);
}
