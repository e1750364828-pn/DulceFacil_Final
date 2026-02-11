package com.uisrael.consumoapi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.uisrael.consumoapi.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ProductoResponseDTO;
import com.uisrael.consumoapi.service.IProductoServicio;

@Service
public class ProductoServicioImpl implements IProductoServicio {

	private final WebClient clienteWeb;
	  
	public ProductoServicioImpl(WebClient clienteWeb) {
		this.clienteWeb = clienteWeb;
	}

	@Override
	public List<ProductoResponseDTO> listarProducto() {
		return clienteWeb
				.get()
				.uri("/producto")
				.retrieve()
				.bodyToFlux(ProductoResponseDTO.class)
				.collectList()
				.block();
	}

	@Override
	public void crearProducto(ProductoRequestDTO dto) {
		clienteWeb
				.post()
				.uri("/producto")
				.bodyValue(dto)
				.retrieve()
				.toBodilessEntity()
				.block();
	}

	@Override
	public ProductoResponseDTO buscarPorId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
