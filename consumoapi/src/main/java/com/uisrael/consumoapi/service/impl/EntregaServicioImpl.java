package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.EntregaResponseDTO;
import com.uisrael.consumoapi.service.IEntregaServicio;

@Service
public class EntregaServicioImpl implements IEntregaServicio {

    private final WebClient entregaWeb;

    public EntregaServicioImpl(WebClient entregaWeb) {
        this.entregaWeb = entregaWeb;
    }

    @Override
    public List<EntregaResponseDTO> listarEntrega() {

        return entregaWeb.get().uri("/entrega").retrieve().bodyToFlux(EntregaResponseDTO.class).collectList().block();
    }

    @Override
    public void crearEntrega(EntregaRequestDTO dto) {

        entregaWeb.post().uri("/entrega").bodyValue(dto).retrieve().toBodilessEntity().block();
    }

    @Override
    public EntregaResponseDTO buscarPorId(int id) {
        // TODO Auto-generated method stub
        return null;
    }
}