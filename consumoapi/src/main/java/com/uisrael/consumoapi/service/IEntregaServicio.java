package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.EntregaRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.EntregaResponseDTO;

public interface IEntregaServicio {
	// listar
	public List<EntregaResponseDTO> listarEntrega();
	
	// crear
	public void crearEntrega(EntregaRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
		
	public EntregaResponseDTO buscarPorId(int id);

} 