package com.agenciaviagem.api.controller;

import com.agenciaviagem.api.dto.AvaliacaoRequest;
import com.agenciaviagem.api.dto.DestinoRequest;
import com.agenciaviagem.api.dto.DestinoUpdateRequest;
import com.agenciaviagem.api.dto.ReservaRequest;
import com.agenciaviagem.api.dto.ReservaResponse;
import com.agenciaviagem.api.model.Destino;
import com.agenciaviagem.api.service.DestinoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/destinos")
public class DestinoController {

    private final DestinoService destinoService;

    public DestinoController(DestinoService destinoService) {
        this.destinoService = destinoService;
    }

    @PostMapping
    public ResponseEntity<Destino> cadastrar(@RequestBody @Valid DestinoRequest request) {
        Destino destino = destinoService.cadastrar(request);
        return ResponseEntity
                .created(URI.create("/api/destinos/" + destino.getId()))
                .body(destino);
    }

    @GetMapping
    public ResponseEntity<List<Destino>> listarOuPesquisar(@RequestParam(required = false) String busca) {
        return ResponseEntity.ok(destinoService.pesquisar(busca));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Destino> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(destinoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Destino> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid DestinoRequest request
    ) {
        return ResponseEntity.ok(destinoService.atualizar(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Destino> atualizarParcialmente(
            @PathVariable Long id,
            @RequestBody @Valid DestinoUpdateRequest request
    ) {
        return ResponseEntity.ok(destinoService.atualizarParcialmente(id, request));
    }

    @PatchMapping("/{id}/avaliacoes")
    public ResponseEntity<Destino> avaliar(
            @PathVariable Long id,
            @RequestBody @Valid AvaliacaoRequest request
    ) {
        return ResponseEntity.ok(destinoService.avaliar(id, request));
    }

    @PostMapping("/{id}/reservas")
    public ResponseEntity<ReservaResponse> reservar(
            @PathVariable Long id,
            @RequestBody @Valid ReservaRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(destinoService.reservar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        destinoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
