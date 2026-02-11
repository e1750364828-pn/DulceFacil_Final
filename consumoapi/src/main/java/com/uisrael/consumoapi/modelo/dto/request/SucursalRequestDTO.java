package com.uisrael.consumoapi.modelo.dto.request;

import lombok.Data;

@Data
public class SucursalRequestDTO {

	private int idSucursal;
	private String nombreSucursal;
	private String ubicacionSucursal;
	private int telefono;
}
