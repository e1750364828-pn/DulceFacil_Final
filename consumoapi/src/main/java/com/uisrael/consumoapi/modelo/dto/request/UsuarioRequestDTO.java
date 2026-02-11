package com.uisrael.consumoapi.modelo.dto.request;

import lombok.Data;

@Data
public class UsuarioRequestDTO {

	private int idUsuario;
	private String nombreUsuario;
	private String rolUsuario;
	private String emailUsuario;
	
}
