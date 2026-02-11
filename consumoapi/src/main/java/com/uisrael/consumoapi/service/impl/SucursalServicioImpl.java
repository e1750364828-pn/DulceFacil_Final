package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.SucursalRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.SucursalResponseDTO;
import com.uisrael.consumoapi.service.ISucursalServicio;

@Service
public class SucursalServicioImpl implements ISucursalServicio {

	private final WebClient clienteWeb;
	  
	public SucursalServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<SucursalResponseDTO> listarSucursal() {
		return clienteWeb
				.get()
				.uri("/sucursal")
				.retrieve()
				.bodyToFlux(SucursalResponseDTO.class)
				.collectList()
				.block();
	}

	@Override
	public void crearSucursal(SucursalRequestDTO dto) {
		clienteWeb
				.post()
				.uri("/sucursal")
				.bodyValue(dto)
				.retrieve()
				.toBodilessEntity()
				.block();
	}

	@Override
	public SucursalResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
