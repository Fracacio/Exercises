package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.model.DataTranslated;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URLEncoder;

public class TraduzirSinopse {
    public static String TraduzirTexto(String text){
        ObjectMapper mapper = new ObjectMapper();

        ConsumoApi consumo = new ConsumoApi();

        String texto = URLEncoder.encode(text);
        String langpair = URLEncoder.encode("en|pt");

        String url = "https://api.mymemory.translated.net/get?q=" + texto + "&langpair=" + langpair;

        String json = consumo.obterDados(url);
        System.out.println(json);

        DataTranslated traducao;
        try {
            traducao = mapper.readValue(json, DataTranslated.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return traducao.responseData().sinopseTraduzida();
    }
}
