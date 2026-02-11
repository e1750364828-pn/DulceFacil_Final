package com.uisrael.consumoapi.modelo.dto.response;

import lombok.Data;

@Data
public class ClienteResponseDTO {

	private int idCliente;
	private String nombre;
	private String apellido;
	private String tipoCliente;
	private String direccionCliente;
	private int telefono;
	
	
	
}
