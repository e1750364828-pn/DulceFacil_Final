package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.DetallePedidoResponseDTO;
import com.uisrael.consumoapi.service.IDetallePedidoServicio;

@Service
public class DetallePedidoServicioImpl implements IDetallePedidoServicio {

	private final WebClient clienteWeb;
	  
	public DetallePedidoServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<DetallePedidoResponseDTO> listarDetallePedido() {
		return clienteWeb
				.get()
				.uri("/detallepedido")
				.retrieve()
				.bodyToFlux(DetallePedidoResponseDTO.class)
				.collectList()
				.block();
	}

	@Override
	public void crearDetallePedido(DetallePedidoRequestDTO dto) {
		clienteWeb
				.post()
				.uri("/detallepedido")
				.bodyValue(dto)
				.retrieve()
				.toBodilessEntity()
				.block();
	}

	@Override
	public DetallePedidoResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
