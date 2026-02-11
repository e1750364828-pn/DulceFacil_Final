package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.UsuarioRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.UsuarioResponseDTO;

public interface IUsuarioServicio {
	// listar
	public List<UsuarioResponseDTO> listarUsuario();
	
	// crear
	public void crearUsuario(UsuarioRequestDTO dto);
	
	// actualizar
	
	
	// eliminar
	
	
	// buscar
	public UsuarioResponseDTO buscarPorId(int id);	

}
