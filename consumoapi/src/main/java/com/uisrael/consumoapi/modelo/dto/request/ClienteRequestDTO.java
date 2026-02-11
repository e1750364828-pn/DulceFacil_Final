package com.uisrael.consumoapi.modelo.dto.request;

import lombok.Data;

@Data
public class ClienteRequestDTO {

	private int idCliente;
	private String nombre;
	private String apellido;
	private String tipoCliente;
	private String direccionCliente;
	private int telefono;
}
