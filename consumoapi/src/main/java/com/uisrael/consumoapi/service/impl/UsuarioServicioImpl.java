package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.UsuarioRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.UsuarioResponseDTO;
import com.uisrael.consumoapi.service.IUsuarioServicio;

@Service
public class UsuarioServicioImpl implements IUsuarioServicio {

	private final WebClient clienteWeb;
	  
	public UsuarioServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<UsuarioResponseDTO> listarUsuario() {
		return clienteWeb
				.get()
				.uri("/usuario")
				.retrieve()
				.bodyToFlux(UsuarioResponseDTO.class)
				.collectList()
				.block();
	}

	@Override
	public void crearUsuario(UsuarioRequestDTO dto) {
		clienteWeb
				.post()
				.uri("/usuario")
				.bodyValue(dto)
				.retrieve()
				.toBodilessEntity()
				.block();
	}

	@Override
	public UsuarioResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
