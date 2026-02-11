package com.uisrael.consumoapi.modelo.dto.response;

import lombok.Data;

@Data
public class UsuarioResponseDTO {

	private int idUsuario;
	private String nombreUsuario;
	private String rolUsuario;
	private String emailUsuario;
	
}
