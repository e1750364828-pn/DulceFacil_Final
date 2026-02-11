package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.PedidoResponseDTO;
import com.uisrael.consumoapi.service.IPedidoServicio;

@Service
public class PedidoServicioImpl implements IPedidoServicio {

	private final WebClient clienteWeb;
	  
	public PedidoServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<PedidoResponseDTO> listarPedido() {
		return clienteWeb
				.get()
				.uri("/pedido")
				.retrieve()
				.bodyToFlux(PedidoResponseDTO.class)
				.collectList()
				.block();
	}

	@Override
	public void crearPedido(PedidoRequestDTO dto) {
		clienteWeb
				.post()
				.uri("/pedido")
				.bodyValue(dto)
				.retrieve()
				.toBodilessEntity()
				.block();
	}

	@Override
	public PedidoResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
