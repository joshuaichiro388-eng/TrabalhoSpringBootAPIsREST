package br.edu.unespar.hotel.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.service.QuartoService;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService service;

    public QuartoController(QuartoService service) {
        this.service = service;
    }

    //CRUD

    @GetMapping
    public List<Quarto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quarto> buscar(@PathVariable Long id) {
        Quarto quarto = service.buscarPorId(id);

        if (quarto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(quarto);
    }

    @PostMapping
    public ResponseEntity<Quarto> adicionar(@RequestBody Quarto quarto) {
        Quarto criado = service.adicionar(quarto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Quarto> atualizar(@PathVariable Long id,
                                            @RequestBody Quarto quarto) {
        Quarto atualizado = service.atualizar(id, quarto);

        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        boolean removido = service.remover(id);

        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tipo")
    public List<Quarto> buscarPorTipo(@RequestParam Tipo tipo) {
        return service.buscarPorTipo(tipo);
    }

    //Desafio 58

    @GetMapping("/disponiveis")
    public List<Quarto> disponiveis() {
        return service.listarDisponiveis();
    }

    //Desafio 59

    @GetMapping("/consulta")
    public List<Quarto> consultar(
            @RequestParam(required = false) Tipo tipo,
            @RequestParam(required = false) Double valorMaximo,
            @RequestParam(required = false) Disponibilidade disponibilidade) {

        return service.consultar(tipo, valorMaximo, disponibilidade);
    }

    // Desafio 60

    @GetMapping("/{id}/preco")
    public ResponseEntity<Map<String, Object>> preco(
            @PathVariable Long id,
            @RequestParam int dias,
            @RequestParam TipoTarifa tipoTarifa) {

        if (dias <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Double total = service.calcularPreco(id, dias, tipoTarifa);

        if (total == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("quartoId", id);
        resposta.put("dias", dias);
        resposta.put("tipoTarifa", tipoTarifa);
        resposta.put("valorTotal", total);

        return ResponseEntity.ok(resposta);
    }
}
