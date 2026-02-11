package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.PedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.PedidoResponseDTO;

public interface IPedidoServicio {
	// listar
	public List<PedidoResponseDTO> listarPedido();
	
	// crear
	public void crearPedido(PedidoRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
	public PedidoResponseDTO buscarPorId(int id);	

}
