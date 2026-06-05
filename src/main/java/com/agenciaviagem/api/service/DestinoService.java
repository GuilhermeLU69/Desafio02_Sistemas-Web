package com.agenciaviagem.api.service;

import com.agenciaviagem.api.dto.AvaliacaoRequest;
import com.agenciaviagem.api.dto.DestinoRequest;
import com.agenciaviagem.api.dto.DestinoUpdateRequest;
import com.agenciaviagem.api.dto.ReservaRequest;
import com.agenciaviagem.api.dto.ReservaResponse;
import com.agenciaviagem.api.exception.DestinoNaoEncontradoException;
import com.agenciaviagem.api.exception.VagasInsuficientesException;
import com.agenciaviagem.api.model.Destino;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DestinoService {

    private final List<Destino> destinos = new ArrayList<>();
    private final AtomicLong proximoId = new AtomicLong(1);

    public DestinoService() {
        cadastrar(new DestinoRequest(
                "Gramado",
                "Rio Grande do Sul, Brasil",
                "Pacote para serra gaucha com passeios, hotel e cafe da manha.",
                BigDecimal.valueOf(1890.00),
                5,
                20
        ));
        cadastrar(new DestinoRequest(
                "Porto de Galinhas",
                "Pernambuco, Brasil",
                "Viagem para praias, piscinas naturais e atividades turisticas locais.",
                BigDecimal.valueOf(2450.00),
                7,
                15
        ));
    }

    public List<Destino> listarTodos() {
        return destinos.stream()
                .sorted(Comparator.comparing(Destino::getId))
                .toList();
    }

    public Destino cadastrar(DestinoRequest request) {
        Destino destino = new Destino(
                proximoId.getAndIncrement(),
                request.nome(),
                request.localizacao(),
                request.descricao(),
                request.precoPacote(),
                request.diasPacote(),
                request.vagasDisponiveis(),
                0.0,
                0
        );

        destinos.add(destino);
        return destino;
    }

    public List<Destino> pesquisar(String termo) {
        if (termo == null || termo.isBlank()) {
            return listarTodos();
        }

        String termoNormalizado = termo.toLowerCase(Locale.ROOT);

        return destinos.stream()
                .filter(destino -> contem(destino.getNome(), termoNormalizado)
                        || contem(destino.getLocalizacao(), termoNormalizado))
                .sorted(Comparator.comparing(Destino::getId))
                .toList();
    }

    public Destino buscarPorId(Long id) {
        return destinos.stream()
                .filter(destino -> destino.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new DestinoNaoEncontradoException(id));
    }

    public Destino atualizar(Long id, DestinoRequest request) {
        Destino destino = buscarPorId(id);

        destino.setNome(request.nome());
        destino.setLocalizacao(request.localizacao());
        destino.setDescricao(request.descricao());
        destino.setPrecoPacote(request.precoPacote());
        destino.setDiasPacote(request.diasPacote());
        destino.setVagasDisponiveis(request.vagasDisponiveis());

        return destino;
    }

    public Destino atualizarParcialmente(Long id, DestinoUpdateRequest request) {
        Destino destino = buscarPorId(id);

        if (request.nome() != null && !request.nome().isBlank()) {
            destino.setNome(request.nome());
        }
        if (request.localizacao() != null && !request.localizacao().isBlank()) {
            destino.setLocalizacao(request.localizacao());
        }
        if (request.descricao() != null && !request.descricao().isBlank()) {
            destino.setDescricao(request.descricao());
        }
        if (request.precoPacote() != null) {
            destino.setPrecoPacote(request.precoPacote());
        }
        if (request.diasPacote() != null) {
            destino.setDiasPacote(request.diasPacote());
        }
        if (request.vagasDisponiveis() != null) {
            destino.setVagasDisponiveis(request.vagasDisponiveis());
        }

        return destino;
    }

    public Destino avaliar(Long id, AvaliacaoRequest request) {
        Destino destino = buscarPorId(id);

        int quantidadeAtual = destino.getQuantidadeAvaliacoes();
        double somaAtual = destino.getMediaAvaliacao() * quantidadeAtual;
        int novaQuantidade = quantidadeAtual + 1;
        double novaMedia = (somaAtual + request.nota()) / novaQuantidade;

        destino.setQuantidadeAvaliacoes(novaQuantidade);
        destino.setMediaAvaliacao(arredondar(novaMedia));

        return destino;
    }

    public ReservaResponse reservar(Long id, ReservaRequest request) {
        Destino destino = buscarPorId(id);

        if (request.quantidadePessoas() > destino.getVagasDisponiveis()) {
            throw new VagasInsuficientesException();
        }

        int vagasRestantes = destino.getVagasDisponiveis() - request.quantidadePessoas();
        destino.setVagasDisponiveis(vagasRestantes);

        return new ReservaResponse(
                destino.getId(),
                destino.getNome(),
                request.nomeCliente(),
                request.quantidadePessoas(),
                vagasRestantes,
                "Reserva realizada com sucesso."
        );
    }

    public void excluir(Long id) {
        Destino destino = buscarPorId(id);
        destinos.remove(destino);
    }

    private boolean contem(String valor, String termoNormalizado) {
        return valor != null && valor.toLowerCase(Locale.ROOT).contains(termoNormalizado);
    }

    private double arredondar(double valor) {
        return BigDecimal.valueOf(valor)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}
