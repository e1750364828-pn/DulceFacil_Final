package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.DetallePedidoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.DetallePedidoResponseDTO;

public interface IDetallePedidoServicio {
	// listar
	public List<DetallePedidoResponseDTO> listarDetallePedido();
	
	// crear
	public void crearDetallePedido(DetallePedidoRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
	public DetallePedidoResponseDTO buscarPorId(int id);	

}
