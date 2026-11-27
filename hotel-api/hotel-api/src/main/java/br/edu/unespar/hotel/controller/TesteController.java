package br.edu.unespar.hotel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;

@RestController
public class TesteController {

    @GetMapping("/teste")
    public String teste() {
        return "SistemaHotel funcionando";
    }

    @GetMapping("/quarto")
    public Quarto obterQuarto() {
        return new Quarto(1L, 101, 180.0, Tipo.SIMPLES, Disponibilidade.DISPONIVEL);
    }
}
