package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.ProductoRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ProductoResponseDTO;

public interface IProductoServicio {
	// listar
	public List<ProductoResponseDTO> listarProducto();
	
	// crear
	public void crearProducto(ProductoRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
	public ProductoResponseDTO buscarPorId(int id);	

}
