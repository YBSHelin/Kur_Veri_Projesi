package com.example.currencywebapp.controller;

import com.example.currencywebapp.service.CurrencyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    //CurrencyService sınıfını nesne olarak tanımlıyoruz
    private final CurrencyService currencyService;

    public HomeController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    //index.html sınıfına servisten gelen veriyi gönder
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("data", currencyService.getCurrencyData());
        return "index";
    }
}