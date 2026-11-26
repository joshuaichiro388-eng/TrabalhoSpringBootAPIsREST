package br.edu.unespar.hotel.service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import br.edu.unespar.hotel.model.Disponibilidade;
import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.model.TipoTarifa;
import br.edu.unespar.hotel.strategy.EstrategiaPreco;
import br.edu.unespar.hotel.strategy.PrecoNormal;
import br.edu.unespar.hotel.strategy.PrecoPromocional;

@Service
public class QuartoService {

    private final List<Quarto> quartos = new ArrayList<>();

    private long proximoId = 1;

    public QuartoService() {
        quartos.add(new Quarto(proximoId++, 101, 180, Tipo.SIMPLES, Disponibilidade.DISPONIVEL));
        quartos.add(new Quarto(proximoId++, 102, 250, Tipo.DUPLO, Disponibilidade.DISPONIVEL));
    }

    //CRUD

    public List<Quarto> listar() {
        return quartos;
    }

    public Quarto buscarPorId(Long id) {
        return quartos.stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Quarto adicionar(Quarto quarto) {
        quarto.setId(proximoId++);
        quartos.add(quarto);
        return quarto;
    }

    public Quarto atualizar(Long id, Quarto novosDados) {
        Quarto quarto = buscarPorId(id);

        if (quarto == null) {
            return null;
        }

        quarto.setNumero(novosDados.getNumero());
        quarto.setValorDiaria(novosDados.getValorDiaria());
        quarto.setTipo(novosDados.getTipo());

        if (novosDados.getDisponibilidade() != null) {
            quarto.setDisponibilidade(novosDados.getDisponibilidade());
        }

        return quarto;
    }

    public boolean remover(Long id) {
        return quartos.removeIf(q -> q.getId().equals(id));
    }

    public List<Quarto> buscarPorTipo(Tipo tipo) {
        return quartos.stream()
                .filter(q -> q.getTipo() == tipo)
                .toList();
    }

    public List<Quarto> listarDisponiveis() {
        return quartos.stream()
                .filter(q -> q.getDisponibilidade() == Disponibilidade.DISPONIVEL)
                .toList();
    }

    public List<Quarto> consultar(Tipo tipo,
                                  Double valorMaximo,
                                  Disponibilidade disponibilidade) {

        Predicate<Quarto> filtro = q -> true;

        if (tipo != null) {
            filtro = filtro.and(q -> q.getTipo() == tipo);
        }

        if (valorMaximo != null) {
            filtro = filtro.and(q -> q.getValorDiaria() <= valorMaximo);
        }

        if (disponibilidade != null) {
            filtro = filtro.and(q -> q.getDisponibilidade() == disponibilidade);
        }

        return quartos.stream()
                .filter(filtro)
                .toList();
    }

    //Desafio 60

    public Double calcularPreco(Long id, int dias, TipoTarifa tipoTarifa) {
        Quarto quarto = buscarPorId(id);

        if (quarto == null) {
            return null;
        }

        EstrategiaPreco estrategia = switch (tipoTarifa) {
            case NORMAL -> new PrecoNormal();
            case PROMOCIONAL -> new PrecoPromocional();
        };

        return estrategia.calcular(quarto.getValorDiaria(), dias);
    }
}
