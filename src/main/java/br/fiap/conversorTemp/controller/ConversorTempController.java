package br.fiap.conversorTemp.controller;

import br.fiap.conversorTemp.service.ConversorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConversorTempController {
    private final ConversorService service;

    public ConversorTempController(ConversorService service){
        this.service = service;
        //OBS: O Controller interage com o Service automaticamente e já faz o new... implicitamente
        //isso é caracteristica do Springboot
    }

    @PostMapping("/converter")
    public String converter(@RequestParam double celsius, Model model){
        double fahrenheit = service.paraFahrenheit(celsius);
        model.addAttribute("fahrenheit", fahrenheit);
        model.addAttribute("celcius", celsius);
        return "index";
    }
}
