package com.uisrael.consumoapi.service;

import java.util.List;

import com.uisrael.consumoapi.modelo.dto.request.ClienteRequestDTO;
import com.uisrael.consumoapi.modelo.dto.response.ClienteResponseDTO;

public interface IClienteServicio {
	//listar
	public List<ClienteResponseDTO> listarCliente();
	
	//crear
	public void crearCliente(ClienteRequestDTO dto);
	
	//actualizar
	
	
	//eliminar
	
	
	//buscar
	public ClienteResponseDTO buscarPorId(int id);	

}
