package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.SucursalRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.SucursalResponseDTO;

public interface ISucursalServicio {
	// listar
	public List<SucursalResponseDTO> listarSucursal();
	
	// crear
	public void crearSucursal(SucursalRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
	public SucursalResponseDTO buscarPorId(int id);	

}
