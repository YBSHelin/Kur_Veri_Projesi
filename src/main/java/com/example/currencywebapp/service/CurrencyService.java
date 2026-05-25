package com.example.currencywebapp.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CurrencyService {

    public String getCurrencyData() {
        //url'ye istek atıyoruz-api key yok-ücretsiz
        String url = "https://open.er-api.com/v6/latest/USD";

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, String.class);
    }
}