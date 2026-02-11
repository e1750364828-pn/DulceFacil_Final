package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ClienteResponseDTO;
import com.uisrael.consumoapi.service.IClienteServicio;

@Service
public class ClienteServicioImpl implements IClienteServicio{

	
	private final WebClient clienteWeb;
	  
	public ClienteServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<ClienteResponseDTO> listarCliente() {

		return clienteWeb.get().uri("/cliente").retrieve().bodyToFlux(ClienteResponseDTO.class).collectList().block();
	}

	@Override
	public void crearCliente(ClienteRequestDTO dto) {
		clienteWeb.post().uri("/cliente").bodyValue(dto).retrieve().toBodilessEntity().block();
	}

	@Override
	public ClienteResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
